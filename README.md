# Solar RF

昼間に発電するソーラーパネル（基本40 / 上級160 / 究極640 RF/t、雨天は半分）。隣接ブロックへForge EnergyとCoFH RFの両方で自動送電。右クリックで状態表示。出力と蓄電量は設定ファイルで変更可能。

| Minecraft | バージョン | ソース |
|---|---|---|
| 1.10.2 | 1.0.0 | `1.10.2/` |

- modid: `solarrf`
- 配布jarのファイル名は常に `solarrf.jar`（Prismで同じMODとして上書きされるよう固定）。バージョンは `mcmod.info` で管理しています。
- 完成したjarは [Releases](../../releases) にあります。タグは `<Minecraftバージョン>-v<MODバージョン>`（例: `1.10.2-v1.0.0`）。

## フォルダ構成

```
<Minecraftバージョン>/
  src/main/java/       … Javaソース
  src/main/resources/  … mcmod.info・テクスチャ・モデル・言語ファイルなど
```

## ビルドについて

現在は Minecraft / Forge から作ったコンパイル用の部品を使って手元でビルドしています。これらは配布できないため、このリポジトリには含めていません。
ソースは Forge の通常のフォルダ構成（`src/main/java`・`src/main/resources`）に合わせてあるので、ForgeGradle のプロジェクトに入れてビルドすることもできます。

全MODの一覧は [dl47s-mods](https://github.com/DoLonaAnd/dl47s-mods) を見てください。

## ライセンス

MIT License
