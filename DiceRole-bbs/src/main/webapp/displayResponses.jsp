<%@ page contentType="text/html; charset=UTF-8"%>
<%-- foreachなどのアクション --%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>DiceRole-bbs コメント一覧</title>
<%-- CSS --%>
<!-- リセットCSS 読み込み -->
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/destyle.css@3.0.2/destyle.css">

<!-- style.css 読み込み -->
<link rel="stylesheet" href="css/all.css">

<link rel="stylesheet" href="css/displayResponses.css">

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
		<%-- スレッドの情報を表示 --%>
		<h1 class="title-container">コメント一覧</h1>
		<div class="thread-info-list">
			<h1>
				<c:out value="${thTitle}" escapeXml="true" />
			</h1>
			<p>
				<c:out value="${thDescription}" escapeXml="true" />
			</p>
		</div>

		<c:if test="${nullCommentMessage == 'ze'}">
			<p class="null-comment-message">注意：コメントは空白のみにできません</p>
		</c:if>
		
		<%-- コメントがない時に表示するエラーメッセージ --%>
		<c:if test="${nullResponseMessage != null}">
			<h2 class="not-res-message">${nullResponseMessage}</h2>
		</c:if>
		<c:if test="${nullResponseMessage == null}">
			<%-- コメントを表示するforeach --%>
			<c:forEach var="response" items="${responses}" varStatus="status">
				<div class="response ${response.resFlag == 0 ? 'deleted-response' : ''}" id="response-${response.resId}">

					<div class="creator-container">
					<p class="creator-number">
						<c:out value="${(resNumber - status.index) - (currentPageNumber - 1) * 10}"
							escapeXml="true" />
					</p>
						<div class="creator-item-warrper">
							<div class="creator-item">
								<p class="creator-label">ユーザー名：</p>
								<p class="creator-value">
									<c:out value="${response.resUsername}" escapeXml="true" default="通りすがりの名無し" />
								</p>
							</div>
							<div class="creator-item">
								<p class="creator-label">投稿時刻：</p>
								<p class="creator-value">
									<c:out value="${response.resTime}" escapeXml="true" />
								</p>
							</div>
						</div>
					</div>

					<div class="description-container">
						<p class="description">
							<c:out value="${fn:trim(response.resContent)}" escapeXml="true" />
						</p>
					</div>
					<%-- 管理者がログイン中なら、削除するか表示するか選べる --%>
					<c:if test="${loginFlag == 1}">
						<form action="changeResponseFlagServlet" method="post">
							<input type="hidden" name="threadId" value="${threadId}">
							<input type="hidden" name="resId" value="${response.resId}">
							<input type="hidden" name="resFlag" value="${response.resFlag}">
							<input type="hidden" name="currentPageNumber"
								value="${currentPageNumber}"> 
								<label>
									<button type="submit" class="toggle-btn ${response.resFlag == 1 ? 'delete-btn' : 'display-btn'}">
										<c:if test="${response.resFlag == 1}">非表示</c:if>
										<c:if test="${response.resFlag == 0}">表示</c:if>
									</button>
							</label>
						</form>
					</c:if>
				</div>
			</c:forEach>
		</c:if>

		<%-- ページ移動のform --%>
		<div class="paging">
			<form action="displayResponsesServlet" method="get">
				<label> <input type="hidden" name="currentPageNumber"
					value="1"> <input type="hidden" name="threadId"
					value="${threadId}">
					<button type="submit">&lt;&lt;</button>
				</label>
			</form>
			<form action="displayResponsesServlet" method="get">
				<label> <input type="hidden" name="currentPageNumber"
					value="${currentPageNumber - 1}"> <input type="hidden"
					name="threadId" value="${threadId}">
					<button type="submit">&lt;</button>
				</label>
			</form>
			<p class="current-page-number">
				<c:out value="${currentPageNumber}" escapeXml="true" />
				/
				<c:out value="${maxPageNumber}" escapeXml="true" />
			</p>
			<form action="displayResponsesServlet" method="get">
				<label> <input type="hidden" name="currentPageNumber"
					value="${currentPageNumber + 1}"> <input type="hidden"
					name="threadId" value="${threadId}">
					<button type="submit">&gt;</button>
				</label>
			</form>
			<form action="displayResponsesServlet" method="get">
				<label> <input type="hidden" name="currentPageNumber"
					value="${maxPageNumber}"> <input type="hidden"
					name="threadId" value="${threadId}">
					<button type="submit">&gt;&gt;</button>
				</label>
			</form>
		</div>

		<%-- コメント投稿用form --%>
		<div class="post-res-wapper">
			<h1 class="post-nav-container">コメント投稿</h1>
			<form action="postResponseServlet" method="post">
				<label class="username post-textarea"><p>ユーザー名</p>
					<textarea name="resUsername" placeholder="30文字まで" maxlength="30"></textarea>
				</label> 
				<label class="comment post-textarea"><p>コメント</p> 
					<textarea name="resContent" placeholder="500文字まで：入力必須" maxlength="500" required></textarea>
				</label> 
				<input type="hidden" name="threadId" value="${threadId}">
				<button type="submit" class="post-res-button">投稿</button>
			</form>
		</div>

			<!--　ーーーーーーーーーーー スクロールボタンーーーーーーーーーーーーーー -->
<div class="scroll-btn-container">
	<a href="#top" class="scroll-btn">△</a>
	<a href="#bottom" class="scroll-btn">▽</a>
  </div>

		<script>
			var loginFlag = ${loginFlag != null ? loginFlag : 0};
			console.log("loginFlag JSP:", loginFlag);
		</script>
	<script src="js/script.js"></script>
</body>
</html>