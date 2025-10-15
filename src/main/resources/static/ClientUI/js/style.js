$(document).ready(function(){
    resize(); scroll();

    $(window).scroll(function(){
        scroll();
    });

    $(window).resize(function(){
        resize();
    });

    $('#header .btn_menu').on('click',function() {
        $('.header_wrap').toggleClass('on');
    });
    $('#header .btn_hire .ico_01').addClass('active')
    setInterval(function () {
        $('#header .btn_hire .ico_01').toggleClass('active')
    },3000);

    //tab
    $('.tab > li').each(function () {
        let tabLi = $(this),
            tabLiIdx = tabLi.index();
        tabLi.find('a').on('click', function () {
            tabLi.addClass('active').siblings().removeClass('active');
            tabLi.parent('.tab').siblings('.tab_cont').children('.cont').eq(tabLiIdx).addClass('active').siblings().removeClass('active');
        });
    });

    setTimeout(function () {
        $('.sub_container:not(.detail) .sub_tit_area').addClass('on');
    },100);

    AOS.init({
        duration: 1200,
    });
});

function scroll(){
    let sct = $(window).scrollTop();

    if(sct > 0){
        $('#wrap.main > div').removeClass('on');
        $('#header').addClass('scroll');
    }else{
        $('#wrap.main > div').addClass('on');
        $('#header').removeClass('scroll');
    }
}

function resize(){
    let winW = $(window).outerWidth(),
        containerH = $('#container').outerHeight();

    if(winW >= 1024){ //pc
    }else{ //tablet & mobile
        tabPos();
    }

    setVh();
}

function setVh() {
    let vh = window.innerHeight * 0.01;
    document.documentElement.style.setProperty('--vh', `${vh}px`);
}

function tabPos() {
    $('.tab > li').each(function () {
        let tabLi = $(this);

        tabLi.find('a').on('click', function (e) {
            var left = $(this).offset().left;
            var tabLeft = $(this).parents('.tab').scrollLeft();
            $(this).parents('.tab').animate({scrollLeft : tabLeft+left}, 400);
        });
    });
}