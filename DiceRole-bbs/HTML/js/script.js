document.addEventListener("DOMContentLoaded", function() {
    // ヘッダーのアニメーション
    let title = document.querySelector(".main_header h1");
    let letters = title.textContent.split(""); // 文字を分割
    title.innerHTML = ''; // 元のテキストを削除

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

    animateText();

    // メニューリンクのアクティブ状態管理
    const menuLinks = document.querySelectorAll("ul li a");

    function setActiveLink() {
        const activePage = sessionStorage.getItem("activePage");
        menuLinks.forEach(link => {
            if (link.href === activePage) {
                link.classList.add("active");
            } else {
                link.classList.remove("active");
            }
        });
    }

    menuLinks.forEach(link => {
        link.addEventListener("click", function () {
            sessionStorage.setItem("activePage", this.href);
        });
    });

    window.addEventListener("load", function () {
        if (performance.navigation.type === 1) {
            sessionStorage.removeItem("activePage");
        }
        setActiveLink();
    });

    window.addEventListener("popstate", function () {
        sessionStorage.removeItem("activePage");
        menuLinks.forEach(link => link.classList.remove("active"));
    });

    // スクロールボタンの処理
    document.querySelector(".scroll-btn-container a[href='#top']").addEventListener("click", function (e) {
        e.preventDefault();
        window.scrollTo({ top: 0, behavior: "smooth" });
    });

    document.querySelector(".scroll-btn-container a[href='#bottom']").addEventListener("click", function (e) {
        e.preventDefault();
        window.scrollTo({ top: document.body.scrollHeight, behavior: "smooth" });
    });

    setActiveLink();
});
