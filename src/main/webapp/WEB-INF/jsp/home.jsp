<%@ include file="common/header.jspf"%>

<div class="p-5 mb-4 bg-light rounded-3">
	<div class="container-fluid py-5">
		<h1 class="display-5 fw-bold">Dobro dosli na BeautyFinder</h1>
		<p class="col-md-8 fs-4">Vas lokalni adresar najboljih kozmetickih
			salona. Pronadjite, ocenite i podelite svoja iskustva.</p>
		<a href="<c:url value="/saloni"/>" class="btn btn-primary btn-lg"
			type="button"> Pogledaj sve salone </a>

		<security:authorize access="!isAuthenticated()">
			<a href="<c:url value="/registracija"/>"
				class="btn btn-success btn-lg" type="button"> Registruj se </a>
		</security:authorize>
	</div>
</div>

<div class="row align-items-md-stretch">
	<div class="col-md-6">
		<div class="h-100 p-5 text-white bg-dark rounded-3">
			<h2>Pronadji salon</h2>
			<p>Pretrazite nasu bazu frizera, manikira, kozmeticara i masaznih
				centara u Vasem gradu.</p>
		</div>
	</div>
	<div class="col-md-6">
		<div class="h-100 p-5 bg-light border rounded-3">
			<h2>Ostavi recenziju</h2>
			<p>Podelite Vasa iskustva sa zajednicom. Pomozite drugima da
				naprave pravi izbor, a salonima da unaprede svoju uslugu.</p>
		</div>
	</div>
</div>

<%@ include file="common/footer.jspf"%>