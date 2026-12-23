# Roblox Auto Pilot (Android starter project)

このプロジェクトは、Robloxを起動し、画面右上に移動可能なON/OFFパネルを表示するAndroid Studio用の試作です。

## できること
- Androidの「他のアプリの上に重ねて表示」権限を使ったフローティングパネル
- パネルのドラッグ移動
- ON/OFF表示の切り替え
- Robloxアプリ（`com.roblox.client`）の起動

## 重要な制限
この版のON/OFFはUI表示だけで、Roblox内のキャラクター操作は実行しません。Shizuku接続・入力イベント送信もまだ実装していません。したがって、完全自動操作アプリや完成APKではありません。

## ビルド
1. Android Studioでこのフォルダを開く
2. Gradle同期を行う
3. Android端末またはエミュレーターを接続
4. Build > Build Bundle(s) / APK(s) > Build APK(s)

Android Studioが必要なSDK/Gradleを案内した場合はインストールしてください。


## PCなしでビルドする場合（スマホ＋GitHub）
このZIPにはGitHub Actionsのビルド設定（`.github/workflows/android-apk.yml`）も含まれています。

1. GitHubで新しい空のリポジトリを作成します。
2. ZIPをスマホで解凍し、中身のファイルとフォルダをリポジトリのルートにアップロードしてコミットします（ZIPそのものを1ファイルとして置くだけでは動きません）。
3. リポジトリの「Actions」タブを開き、`Build Android APK` を選んで実行します。
4. ビルド完了後、実行結果のArtifactsから `RobloxAutoPilot-debug-apk` をダウンロードし、ZIPを解凍して `app-debug.apk` を取り出します。

GitHubアカウントが必要です。GitHubの画面やメニュー名は変更される場合があります。
