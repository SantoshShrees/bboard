document.addEventListener("DOMContentLoaded", function() {
	console.log("loginFlag script:", loginFlag); 

	 
	   if (loginFlag === 1) {
		document.body.style.background = "linear-gradient(135deg, #A1FFCE, #FAFFD1)";
	   } else {
	       document.body.style.backgroundColor = "#ffffff"; 
	   }
	   
	   document.addEventListener("DOMContentLoaded", function() {
	       let displayButtons = document.querySelectorAll(".display-btn");
	       
	       displayButtons.forEach(function(button) {
	           button.addEventListener("click", function() {
	               let threadId = this.dataset.threadId; 
	               let action = this.textContent === "表示" ? "hide" : "show"; 

	               fetch(`/updateThreadStatus?threadId=${threadId}&action=${action}`, {
	                   method: "POST",
	               })
	               .then(response => response.json())
	               .then(data => {
	                   if (data.success) {
	                      
	                       if (action === "hide") {
	                           this.textContent = "表示";
	                           this.closest(".thread").classList.add("deleted-thread"); 
	                           this.textContent = "非表示";
	                           this.closest(".thread").classList.remove("deleted-thread"); 
	                       }
	                   } else {
	                       alert("error!");
	                   }
	               })
	               .catch(error => console.error("error:", error));
	           });
	       });
	   });
    // ヘッダーのアニメーション
    let title = document.querySelector(".main_header h1");
    let letters = title.textContent.split(""); // 文字を分割
    title.innerHTML = ''; // 元のテキストを削除

    // Create spans for each letter
    letters.forEach(function(letter) {
        let span = document.createElement("span");
        span.textContent = letter;
        title.appendChild(span);
    });

    let spans = title.querySelectorAll("span");
    let direction = 1;
    let position = 0;

    function animateText() {
        // 文字を順番に表示
        spans.forEach(function(span, index) {
            setTimeout(function() {
                span.style.opacity = 1;
            }, 100 * index);
        });

        // 文字をジャンプさせる
        requestAnimationFrame(function moveTitle() {
            spans.forEach(function(span, index) {
                let offset = Math.sin((position + index) * 0.1) * 5;
                span.style.transform = `translateY(${offset}px)`;
            });

            if (position > 30 || position < 0) {
                direction *= -1;
            }
            position += direction;

            requestAnimationFrame(moveTitle);
        });

        // 2秒後に文字を非表示
        setTimeout(function() {
            spans.forEach(function(span) {
                span.style.opacity = 0;
            });
        }, 2000);

        // 2.5秒後に再開
        setTimeout(function() {
            animateText();
        }, 2500);
    }

    // Call the animate function after setting up spans
    animateText();
    
    // スクロールボタンの処理
    document.querySelector(".scroll-btn-container a[href='#top']").addEventListener("click", function (e) {
        e.preventDefault();
        window.scrollTo({ top: 0, behavior: "smooth" });
    });

    document.querySelector(".scroll-btn-container a[href='#bottom']").addEventListener("click", function (e) {
        e.preventDefault();
        window.scrollTo({ top: document.body.scrollHeight, behavior: "smooth" });
    });

    setActiveLink(); // ページ内リンクのアクティブ表示
});
