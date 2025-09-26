<%@ page contentType="text/html; charset=UTF-8"%>
<%-- foreachなどのアクション --%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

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

<link rel="stylesheet" href="css/displayThreads.css">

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
		<div class="search-container">
			<form action="displayThreadsServlet" method="get" class="search-form">

				<label>
					<p class="search-label">検索</p>
					<input type="hidden" name="currentPageNumber" value="1">
					<%-- <c:choose>
					<c:when test="${condition != null and conditionType != null}"> 
						<input type="text" placeholder="50文字までを入力" maxlength="50" name="condition" class="search-input" value="${condition}" required>
					</c:when>
					<c:otherwise> --%>
						<input type="text" placeholder="50文字までを入力" maxlength="50" name="condition" class="search-input" required>
					<%-- </c:otherwise>
					</c:choose>
					<button type="reset" class="reset-button">入力リセット</button> --%>
				</label>
				<div class="search-dropdown">
					<select name="conditionType" class="search-select">
						<option value="all" ${conditionType == 'all' ? 'selected' : ''}>全ての条件で検索</option>
						<option value="title" ${conditionType == 'title' ? 'selected' : ''}>タイトルで検索</option>
						<option value="username" ${conditionType == 'username' ? 'selected' : ''}>作成者名で検索</option>
						<option value="description" ${conditionType == 'description' ? 'selected' : ''}>説明文で検索</option>

					</select> <span class="dropdown-icon">▼</span>
				</div>
				<button type="submit" class="search-button">検索</button>
			</form>
		</div>
	
				<div class="title-container">
					<h1>スレッド一覧</h1>
				</div>
				<c:if test="${condition != null and conditionType != null}">
					<div class="thread-list-container">
						<c:if test="${conditionType == 'all'}">
							<h2>「<c:out value="${condition}" escapeXml="true" />」を含むスレッドを検索</h2>
						</c:if>
						<c:if test="${conditionType == 'title'}">
							<h2>「<c:out value="${condition}" escapeXml="true" />」を含むタイトルを検索</h2>
						</c:if>
						<c:if test="${conditionType == 'username'}">
							<h2>「<c:out value="${condition}" escapeXml="true" />」を含む製作者を検索</h2>
						</c:if>
						<c:if test="${conditionType == 'description'}">
							<h2>「<c:out value="${condition}" escapeXml="true" />」を含むスレッド説明文を検索</h2>
						</c:if>
					</div>
				</c:if>
				
			<c:if test="${nullThreadMessage != null}">
				<p class="null-text">${nullThreadMessage}</p>
			</c:if>
			<c:if test="${nullThreadMessage == null}">
				<c:forEach var="thread" items="${threads}" varStatus="status">
					<div class="thread ${thread.thFlag == 0 ? 'deleted-thread' : ''}" id="thread-${thread.thId}">

						<div class="thread-header-container">
							<form action="displayResponsesServlet" method="get">
								<input type="hidden" name="threadId" value="${thread.thId}">
								<input type="hidden" name="currentPageNumber" value="1">
								<label class="thread-header">
									<p>
										<span class="thread-title"><c:out value="${thread.thTitle}" escapeXml="true" /></span>
										<span class="comment-count">(<c:out value="${thread.thDisplayResCount}" escapeXml="true" />)</span>
									</p>
									<button type="submit"></button>
								</label>
							</form>
						</div>
					
						<div class="creator-container">
							<div class="creator-item">
								<p class="creator-label">作成者名：</p>
								<p class="creator-value">
									<c:out value="${thread.thUsername}" escapeXml="true" default="通りすがりの名無し" />
								</p>
							</div>
							<div class="creator-item">
								<p class="creator-label">作成時刻：</p>
								<p class="creator-value">
									<c:out value="${thread.thCreatedAt}" escapeXml="true" />
								</p>
							</div>
						</div>
					
						<div class="description-container">
							<p class="description">
								<c:out value="${thread.thDescription}" escapeXml="true" default="説明なし" />
							</p>
						</div>
					
						<p class="new-time">最新更新時刻：</p>
						<p class="new-time-value">
							<c:out value="${thread.thUpdatedAt}" escapeXml="true" />
						</p>
	
					
						<p>	<c:if test="${loginFlag == null or loginFlag == 0}">												
						</p>
						</div>
					</c:if> 
	
						
						<%-- 管理者がログイン中なら、削除するか表示するか選べる --%>
						<c:if test="${loginFlag == 1}">
							<p>表示コメント数：
								<c:out value="${thread.thDisplayResCount}" escapeXml="true" />
							</p>
							<p>非表示コメント数：
								<c:out value="${thread.thDeleteResCount}" escapeXml="true" />
							</p>
	
							<form action="changeThreadFlagServlet" method="post">
								<input type="hidden" name="thId" value="${thread.thId}">
								<input type="hidden" name="thFlag" value="${thread.thFlag}">
								<input type="hidden" name="currentPageNumber" value="${currentPageNumber}">
								<c:if test="${condition != null and conditionType != null}">
									<input type="hidden" name="condition" value="${condition}">
									<input type="hidden" name="conditionType" value="${conditionType}">
								</c:if>
								
								<label>
									<button type="submit" class="toggle-btn ${thread.thFlag == 1 ? 'delete-btn' : 'display-btn'}">
										<c:if test="${thread.thFlag == 1}">非表示</c:if>
										<c:if test="${thread.thFlag == 0}">表示</c:if>
									</button>
									
								</label>
							</form>
						</c:if>
					</div>
			</c:forEach>
		</c:if>
		<!-- page-moving -->
		<div class="paging">
			<form action="displayThreadsServlet" method="get">
				<label>
					<input type="hidden" name="currentPageNumber" value="1">
					<c:if test="${condition != null and conditionType != null}">
						<input type="hidden" name="condition" value="${condition}">
						<input type="hidden" name="conditionType" value="${conditionType}">
					</c:if>
					<button type="submit">&lt;&lt;</button>
				</label>
			</form>
			<form action="displayThreadsServlet" method="get">
				<label>
					<input type="hidden" name="currentPageNumber" value="${currentPageNumber - 1}">
					<c:if test="${condition != null and conditionType != null}">
						<input type="hidden" name="condition" value="${condition}">
						<input type="hidden" name="conditionType" value="${conditionType}">
					</c:if> 
					<button type="submit">&lt;</button>
				</label>
			</form>
			<p class="current-page-number">
				<c:out value="${currentPageNumber}" escapeXml="true" />
				/
				<c:out value="${maxPageNumber}" escapeXml="true" />
			</p>
			<form action="displayThreadsServlet" method="get">
				<label>
					<input type="hidden" name="currentPageNumber" value="${currentPageNumber + 1}">
					<c:if test="${condition != null and conditionType != null}">
						<input type="hidden" name="condition" value="${condition}">
						<input type="hidden" name="conditionType" value="${conditionType}">
					</c:if>
					<button type="submit">&gt;</button>
				</label>
			</form>
			<form action="displayThreadsServlet" method="get">
				<label>
					<input type="hidden" name="currentPageNumber" value="${maxPageNumber}">
					<c:if test="${condition != null and conditionType != null}">
						<input type="hidden" name="condition" value="${condition}">
						<input type="hidden" name="conditionType" value="${conditionType}">
					</c:if>
          <button type="submit">&gt;&gt;</button>
				</label>
			</form>
		</div>
	</main>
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

	<footer> </footer>
</body>
</html>