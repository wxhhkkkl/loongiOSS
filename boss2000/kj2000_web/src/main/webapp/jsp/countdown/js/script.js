$(document).ready(function(){
	
	/* ---- Countdown timer ---- */
	var cutTime = 30;
	var CLZ=1000;
	var CLZS = 60;
	$('#counter').countdown({
		timestamp : (new Date()).getTime() + cutTime*CLZS*CLZ
	});


	/* ---- Animations ---- */

	$('#links a').hover(
		function(){ $(this).animate({ left: 3 }, 'fast'); },
		function(){ $(this).animate({ left: 0 }, 'fast'); }
	);
	
	$('footer a').hover(
		function(){ $(this).animate({ top: 3 }, 'fast'); },
		function(){ $(this).animate({ top: 0 }, 'fast'); }
	);

	
	/* ---- Using Modernizr to check if the "required" and "placeholder" attributes are supported ---- */



	// for detecting if the browser is Safari
		


});
