<%@ page contentType="text/html; charset=UTF-8" %>


<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>スレッド一覧</title>

<!-- リセットCSS 読み込み -->
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/destyle.css@3.0.2/destyle.css">

<!-- style.css 読み込み -->
<link rel="stylesheet" href="css/all.css">

<link rel="stylesheet" href="css/createThread.css">

<!-- Google Fonts 読み込み -->
<link
	href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&family=Zen+Kaku+Gothic+New:wght@400;500;700&display=swap"
	rel="stylesheet">

</head>
<body>
	<!--header-->
	<header>
		<div class="main_header">
			<a href="http://localhost:8080/DiceRole-bbs/index" div
				class="site-logo"> <video autoplay loop muted playsinline
					width="150">
					<source src="image/BBS.mp4" type="video/mp4">
				</video></a>
			<h1>DICEROLL-BBS</h1>

			<div class="dice dice1"></div>
			<div class="dice dice2"></div>
			<div class="dice dice3"></div>
			<div class="dice dice4"></div>
			<div class="dice dice5"></div>
			<div class="dice dice6"></div>
			<div class="dice dice7"></div>
		</div>
		<div class="button-container">
			<a href="createThread" class="custom-button">スレッド作成</a>

			<form action="displayThreadsServlet" method="get">
				<input type="hidden" name="currentPageNumber" value="1">
				<button type="submit" class="custom-button">スレッド一覧に戻る</button>
			</form>

			<form action="adminServlet" method="get">
				<button type="submit" class="custom-button">管理者</button>
			</form>

		</div>
	</header>
	<main>
		<h1 class="thread-title">スレッド作成</h1>
		<div class="createThreadWapper">
			<c:if test="${message != null}">
				<p class="message">${message}</p>
			</c:if>
			<form action="createThreadServlet" method="post">
				<label class="input-label">
					スレッドタイトル
					<input type="text" name="thTitle" placeholder="50文字まで：入力必須" maxlength="50" class="input-field" required>
				</label>
				
				<label class="input-label">
					ユーザー名
					<input type="text" placeholder="30文字まで" maxlength="30" name="thUsername" class="input-field">
				</label>
				
				<label class="input-label">
					スレッドの説明
					<textarea name="thDescription" placeholder="300文字まで" maxlength="300" class="textarea-field"></textarea> 
				</label>
	
				<label for="submitButton" class="submit-button">作成</label>
				<input type="submit" id="submitButton" class="hidden-submit">
			</form>
		</div>
	</main>
	<%--
	<script>
		var loginFlag = ${loginFlag != null ? loginFlag : 0};
		console.log("loginFlag JSP:", loginFlag);
	</script>
	<script src="js/script.js"></script>
	--%>
</body>
</html>