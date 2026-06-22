# 演習概要
MyClosetは、自分のもっている服を管理するためのアプリケーションです。

作成済みのクラス、インターフェースを活用しつつ、以下のエンドポイントをもつWeb APIを作成してください。

| URL | リクエストメソッド | 説明 |
| --- | --- | --- |
| /api/clothes | GET | 衣服リストの取得 |
| /api/clothes/{id} | GET | IDに基づく衣服の取得 |
| /api/clothes/category/{categoryId} | GET | カテゴリに基づく衣服リストの取得 |
| /api/clothes | POST | 衣服の登録 |
| /api/clothes | PUT | 衣服の編集 |
| /api/clothes/{id}  | DELETE | 衣服の削除 |

## TODO
- データベースを作成してください。
- コントローラーを作成してください。
- サービスクラスを作成してください。
- マッパー(XML)を作成してください。

## ブランチの運用

| ブランチ | 説明 |
|---|---|
| master | 基本的には、触れない。開発完了時に、developブランチをマージする。 |
| develop | 開発管理ブランチ。feature/〇〇からのプルリクエストを受け入れる。<br>プルリクエストを受け入れるにあたっては、必ずレビューを行うこと。 |
| feature/○○ | 個々人の作業用。developブランチのトピックブランチ。<br>developブランチにプルリクエストを送る前に、必ず**developブランチの状態を確認**すること。ローカルとリモートのdevelopブランチに差がある場合は、①developブランチを同期し、②developブランチを自分の作業ブランチにマージ(必要に応じてコンフリクトを解消)してから、プルリクエストを行う。 |

---
## 作成済みクラス・インターフェース
以下は、作成済みのクラス・インターフェースです。

### ドメインクラス

#### Brand
- 衣服のブランド

| フィールド | 説明 |
| --- | --- |
| Integer id | ブランドID |
| String name | ブランド名 |

#### Category
- 衣服のカテゴリ(シャツ、スカートなど)

| フィールド | 説明 |
| --- | --- |
| Integer id | カテゴリID |
| String name | カテゴリ名 |

#### Cothes
- 衣服

| フィールド | 説明 |
| --- | --- |
| Integer id | 衣服ID |
| Brand brand | ブランド |
| Category category | カテゴリ |
| String color | 色 |
| String memo | メモ |
| LocalDateTime registered | 登録日時 |


## インターフェース

#### ClotheMapper
| メソッド | 説明 |
| --- | --- |
| List<Clothes> selectAll() | 衣服リストの取得 |
| Clothes selectById(Integer id) | IDに基づく衣服の取得 |
| List<Clothes> selectByCategory(Integer categoryId) | カテゴリに基づく衣服リストの取得 |
| void insert(Clothes clothes) | 衣服情報の登録 |
| void update(Clothes clothes) | 衣服情報の更新 |
| void deleteById(Integer id) | 衣服情報の削除 |

#### ClotheService
| メソッド | 説明 |
| --- | --- |
| List<Clothes> getClothesList() | 衣服リストの取得 |
| List<Clothes> getClothesList(Integer categoryId) | カテゴリに基づく衣服リストの取得 |
| Clothes getClothesById(Integer id) | IDに基づく衣服の取得 |
| void addClothes(Clothes clothes) | 衣服情報の登録 |
| void editClothes(Clothes clothes) | 衣服情報の編集 |
| void deleteClothesById(Clothes clothes) | 衣服情報の削除 |
