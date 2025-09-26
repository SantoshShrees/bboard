<%@ page pageEncoding="UTF-8"
         isErrorPage="true"
         contentType="text/html; charset=UTF-8" %>
<!doctype html>
<html lang = "ja">
<head>
	<meta charset = "UTF-8">
	<title>DiceRole-bbs エラー</title>
<!-- リセットCSS 読み込み -->
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/destyle.css@3.0.2/destyle.css">

<!-- style.css 読み込み -->
<link rel="stylesheet" href="css/all.css">
<link rel="stylesheet" href="css/error.css">

<!-- Google Fonts 読み込み -->
<link
	href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&family=Zen+Kaku+Gothic+New:wght@400;500;700&display=swap"
	rel="stylesheet">
</head>
<body >
	<div class= "title">
		<h1>404</h1>
	</div>
	<main class = "number-error-main">
		
		<div class="mid">
			<h1>お探しのページ（URL）は見つかりませんでした</h1>
			<h1>下にあるボタンからページをお探しください</h1>
		</div>
		<div class ="return-button">
			<form action="displayThreadsServlet" method="get">
				<input type="hidden" name="currentPageNumber" value="1">
				<button type="submit" class="custom-button">スレッド一覧に戻る</button>
			</form>
		</div> 
	</main>
	<script src="js/script.js"></script>
</body>
</html>