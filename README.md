# Baratas Mod 2.0.0 (Fabric 1.20.1)

Mod de baratas realistas para Minecraft 1.20.1 (Fabric Loader >= 0.15.0 + Fabric API).

## Tipos de Baratas
- **Barata Comum (`baratas:cockroach`)**: Pequena, rápida, spawna em grupos e tem chance de trazer 1 ou 2 Baratas Gigantes junto.
- **Barata Gigante (`baratas:giant_cockroach`)**: Muito maior, carapaça escura, mais vida e dano.
- **Barata Voadora (`baratas:flying_cockroach`)**: Abre as asas e voa na direção do jogador.
- **Barata Saltadora (`baratas:jumping_cockroach`)**: Dá saltos longos e repentinos contra o jogador.

## Como compilar no GitHub Actions
1. Crie um repositório no GitHub e suba todos os arquivos deste ZIP (mantendo a pasta `.github/workflows/build.yml`).
2. Vá na aba **Actions** do repositório.
3. Aguarde o workflow `Build Baratas Mod (Fabric 1.20.1)` terminar.
4. Baixe o artefato `baratas-mod-1.20.1` e coloque o `.jar` dentro da pasta `mods` do seu Minecraft 1.20.1 (Fabric).
