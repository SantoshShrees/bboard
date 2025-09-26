<%@ page contentType="text/html; charset=UTF-8" %>

<%-- このファイル変更するべからず！ No write this file! --%>

<!DOCTYPE html>
<html lang="ja">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  
  <title>スレッド一覧</title>
  
  <!-- リセットCSS 読み込み -->
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/destyle.css@3.0.2/destyle.css">
  
  <!-- style.css 読み込み -->

  <link rel="stylesheet" href="css/index.css">
  
  <!-- Google Fonts 読み込み -->
  <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&family=Zen+Kaku+Gothic+New:wght@400;500;700&display=swap" rel="stylesheet">
</head>
<body>
	<%-- index-mainは仮で命名 --%>

	<div class="index-main">
    	<h1>Welcome To DiceRoll-BBS！</h1>
		<div class="video">  
            <video autoplay loop muted playsinline width="300" height="300">
            <source src="image/BBS.mp4" type="video/mp4">
            </video>
        </div>
    	<form action="./displayThreadsServlet" method="get">
    		<input type="hidden" name="currentPageNumber" value="1">
        	<button type="submit">スレッド一覧へ</button>
    	</form>
    </div>
</body>
</html>
