#!/usr/bin/env bash
# Actualiza tu main con el material del profe CONSERVANDO tu versión
# de EjemplosSentenciaIterativa. Solo hace falta usarlo una vez.
# Antes de tocar nada hace una copia completa de tu carpeta.

CARPETA=UD4/ejemplos_clase/proyectos_intellij/EjemplosSentenciaIterativa
ARREGLO=034e747   # commit del profe que retiró las soluciones
URL_PROFE=${URL_PROFE:-https://github.com/marce-profe/repo-prog-2627.git}

parar() { echo; echo "PARO: $1"; echo "No borres nada. Copia este mensaje y avisa al profe."; exit 1; }

subir() {
    git push -q origin main || parar "actualizado en tu ordenador, pero no se ha podido subir (git push)"
    echo
    echo "LISTO: tienes el material actualizado y tu trabajo conservado."
}

main() {
    raiz=$(git rev-parse --show-toplevel 2>/dev/null) || parar "esta carpeta no es un repositorio git"
    cd "$raiz" || parar "no puedo entrar en $raiz"

    origen=$(git remote get-url origin 2>/dev/null) || parar "no tienes el remoto origin"
    case "$origen" in
        *marce-profe/repo-prog-2627*)
            parar "has clonado el repositorio del profe, no tu fork (README, apartados 1.1 y 1.2)" ;;
    esac
    { git config user.name && git config user.email; } >/dev/null \
        || parar "git no sabe quién eres: configura user.name y user.email"

    copia="$raiz-copia-$(date +%Y%m%d-%H%M%S)"
    cp -r "$raiz" "$copia" || parar "no he podido hacer la copia de seguridad"
    echo "Copia de seguridad en: $copia"

    # 1. Operaciones a medias (la copia conserva lo que hubiera)
    if [ -d "$(git rev-parse --git-path rebase-merge)" ] || [ -d "$(git rev-parse --git-path rebase-apply)" ]; then
        echo "Cancelo un rebase que estaba a medias..."
        git rebase --abort || parar "no he podido cancelar el rebase"
    fi
    if git rev-parse -q --verify MERGE_HEAD >/dev/null; then
        echo "Cancelo un merge que estaba a medias..."
        git merge --abort || parar "no he podido cancelar el merge"
    fi
    [ -z "$(git diff --name-only --diff-filter=U)" ] || parar "hay ficheros en conflicto sin resolver"

    # 2. Comprobaciones
    [ "$(git branch --show-current)" = "main" ] || parar "no estás en la rama main"
    marcas=$(git grep -lE '^(<<<<<<<|>>>>>>>)( |$)' -- '*.java' '*.xml')
    [ -z "$marcas" ] || parar "estos ficheros tienen marcas de conflicto (<<<<<<<):
$marcas"

    # 3. Guardar tu trabajo
    if [ -n "$(git status --porcelain)" ]; then
        echo "Guardo tus cambios en un commit..."
        git add -A && git commit -q -m "Mi trabajo antes de actualizar" || parar "no he podido hacer el commit"
    fi

    # 4. Descargar el material del profe
    git remote get-url upstream >/dev/null 2>&1 || git remote add upstream "$URL_PROFE"
    git fetch -q "$URL_PROFE" +main:refs/remotes/upstream/main || parar "no he podido descargar el material del profe"

    # 5. Ponerte al día con TU fork (otro ordenador...).
    # Si tu fork solo tiene cosas del profe (botón Sync fork), no hace falta: llegan en el paso 6.
    git fetch -q origin || parar "no he podido conectar con tu fork"
    if git rev-parse -q --verify origin/main >/dev/null && ! git merge-base --is-ancestor origin/main HEAD \
            && ! git merge-base --is-ancestor origin/main upstream/main; then
        echo "Tu fork tiene cambios que no están en este ordenador. Los traigo..."
        if ! git merge -q --no-edit origin/main >/dev/null 2>&1; then
            git merge --abort 2>/dev/null
            parar "tu fork y tu ordenador tienen cambios distintos en las mismas líneas"
        fi
    fi

    # 6. Mezclar el material del profe
    if git merge-base --is-ancestor "$ARREGLO" HEAD 2>/dev/null; then
        echo "Ya tenías aplicado el arreglo."
        if ! git merge -q --no-edit upstream/main >/dev/null 2>&1; then
            git merge --abort 2>/dev/null
            parar "hay conflictos con el material nuevo del profe"
        fi
        subir
        return
    fi

    # La salida del merge se oculta: los conflictos de CARPETA se resuelven abajo
    git merge --no-commit --no-ff upstream/main >/dev/null 2>&1
    git rev-parse -q --verify MERGE_HEAD >/dev/null || parar "el merge no ha podido empezar"

    # Dejo la carpeta como la tenías antes del merge (si ya la tenías)
    if git cat-file -e "HEAD:$CARPETA" 2>/dev/null; then
        git checkout -q HEAD -- "$CARPETA" || { git merge --abort; parar "no he podido recuperar tu carpeta"; }
    fi

    conflictos=$(git diff --name-only --diff-filter=U)
    if [ -n "$conflictos" ]; then
        git merge --abort
        parar "hay conflictos en estos ficheros (no se ha mezclado nada):
$conflictos"
    fi

    git commit -q -m "Actualizo desde upstream" || parar "no he podido cerrar el merge"
    subir
}

main
