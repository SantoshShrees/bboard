<%@ page contentType="text/html; charset=UTF-8" %>
<%-- foreachなどのアクション --%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
	<head>
		<meta charset = "UTF-8">
		<title>DiceRole-bbs 管理者</title>
		<%-- CSS --%>
		<!-- リセットCSS 読み込み -->
		<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/destyle.css@3.0.2/destyle.css">

		<!-- style.css 読み込み -->
		<link rel="stylesheet" href="css/all.css">
		<link rel="stylesheet" href="./css/adminpage.css">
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
				class="site-logo"> 
				<video autoplay loop muted playsinline width="150">
					<source src="image/BBS.mp4" type="video/mp4">
				</video>
			</a>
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
		<main  class="${loginFlag == 1 ? 'logged-in' : 'logged-out'}">
			<h1 class="admin-title">管理者アカウント</h1>
			<%-- ログイン機能 --%>
			<c:choose>
				<%-- ログインしていないなら --%>
				<c:when test="${loginFlag == 0 || loginFlag == null}">
					<h1 class="login-condition">管理者ログイン</h1>
					<c:if test="${message != null}"><p class="login-error-message">${message}</p></c:if>
					<div class="admin-form">
						<form action="adminServlet" method="post">
							<div class="admin-container">
								<label class="admin-label"><p>管理者名</p>
									<input type="text" name="name" class="admin-input" maxlength="20" placeholder="20文字までを入力" required>
								</label>
								<label class="admin-label"><p>パスワード</p>
									<input type="password" name="password" class="admin-input" maxlength="20" placeholder="20文字までを入力" required>
								</label>
								<input type="hidden" name="type" value="login">
								<button type="submit" class="admin-button">ログイン</button>
							</div>
						</form>
					</div>
				</c:when>
				<%-- ログインしているなら --%>
				<c:when test="${loginFlag == 1}">
					<h1 class="login-condition"></h1>
					<div class="admin-form">
						<div class="admin-container">
							<p class="logout-nav">現在ログイン中です</p>
							<form action="adminServlet" method="post">
								<input type="hidden" name="type" value="logout">
								<button type="submit" class="admin-button">ログアウト</button>
							</form>
						</div>
					</div>
				</c:when>
			</c:choose>
		</main>
<script>
    var loginFlag = ${loginFlag != null ? loginFlag : 0};
    console.log("loginFlag JSP:", loginFlag); 
</script>
		<script src="js/script.js"></script>
	</body>
</html>