# Maven プロキシ設定トラブルシューティング

## 問題の概要

プロキシ環境（学校・会社ネットワーク）では、**コマンドライン `mvn` にプロキシ設定がない**と  
Maven Central からライブラリをダウンロードできず、Eclipse のプロジェクトでビルドエラーが発生する。

### 発生したエラー

```
Missing artifact org.springframework.boot:spring-boot-starter-validation:jar:4.0.6
Connect to repo.maven.apache.org:443 failed: Connect timed out
```

### 原因

| 設定 | プロキシの適用 |
|---|---|
| Eclipse の「ネットワーク接続」設定 | Eclipse 内部（m2e）のみ有効 |
| コマンドライン `mvn` | **設定なし → Maven Central に接続できない** |

---

## 解決手順

### ステップ 1：`.lastUpdated` ファイルの削除

ダウンロード失敗の古い記録を消去して、Maven が再試行できるようにする。

```cmd
del /s /q "C:\Users\<ユーザー名>\.m2\repository\*.lastUpdated"
```

> **注意：** `<ユーザー名>` は実際のユーザー名（例: `NH20`）に置き換えること。

---

### ステップ 2：`settings.xml` にプロキシ設定を追加

以下のファイルを作成（または編集）する。

**ファイルパス：** `C:\Users\<ユーザー名>\.m2\settings.xml`

```xml
<?xml version="1.0" encoding="UTF-8"?>
<settings xmlns="http://maven.apache.org/SETTINGS/1.0.0"
          xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
          xsi:schemaLocation="http://maven.apache.org/SETTINGS/1.0.0
                              https://maven.apache.org/xsd/settings-1.0.0.xsd">
  <proxies>
    <proxy>
      <id>eclipse-proxy</id>
      <active>true</active>
      <protocol>http</protocol>
      <host>10.140.3.62</host>   <!-- プロキシサーバーのIPアドレス -->
      <port>8080</port>           <!-- プロキシサーバーのポート番号 -->
      <nonProxyHosts>localhost|127.0.0.1</nonProxyHosts>
    </proxy>
  </proxies>
</settings>
```

> **プロキシのIPとポートは** Eclipse の  
> **ウィンドウ → 設定 → 一般 → ネットワーク接続** で確認できる。

---

### ステップ 3：依存関係のダウンロード確認

```cmd
mvn -f pom.xml dependency:resolve
```

`BUILD SUCCESS` が表示されれば完了。

---

### ステップ 4：Eclipse でプロジェクトを更新

1. プロジェクトを右クリック
2. **Maven** → **プロジェクトの更新... (`Alt+F5`)**
3. **OK** をクリック

Eclipse 上のエラーマーカーが消えれば解決。

---

## プロキシ設定の確認方法

### Eclipse のプロキシ確認

**ウィンドウ → 設定 → 一般 → ネットワーク接続**

| 項目 | 確認ポイント |
|---|---|
| アクティブ・プロバイダー | `マニュアル` になっているか |
| HTTP / HTTPS | ホストとポートが正しいか |
| 認証 | 必要な場合はユーザー名・パスワードを設定 |

### プロキシの疎通確認（コマンドライン）

```cmd
curl -x http://<プロキシIP>:<ポート> -s -o nul -w "HTTP Status: %{http_code}" https://repo.maven.apache.org/maven2/
```

`HTTP Status: 200` が返れば接続成功。

---

## ポイントまとめ

> 💡 Eclipse の「ネットワーク接続」設定は Eclipse 内部のみ有効。  
> コマンドラインの `mvn` には **`settings.xml` へのプロキシ記述が別途必要**。

| ファイル | 役割 |
|---|---|
| `~/.m2/settings.xml` | Maven のグローバル設定（プロキシ・リポジトリなど） |
| `~/.m2/repository/` | ダウンロード済みライブラリのローカルキャッシュ |
| `*.lastUpdated` | ダウンロード失敗の記録（残っていると再試行されない） |
