<%@ include file="common/header.jspf"%>

<div class="container">
	<h1 class="mb-4">Svi Saloni</h1>

	<div class="card card-body bg-light mb-4">
		<form action="<c:url value="/saloni"/>" method="get" class="row g-3">
			<div class="col-md-5">
				<label for="grad" class="form-label">Grad</label> <input type="text"
					class="form-control" name="grad" id="grad" value="${selectedGrad}">
			</div>
			<div class="col-md-5">
				<label for="kategorijaId" class="form-label">Kategorija</label> <select
					name="kategorijaId" id="kategorijaId" class="form-select">
					<option value="">-- Sve kategorije --</option>
					<c:forEach var="kat" items="${kategorije}">
						<option value="${kat.id}"
							${kat.id == selectedKategorijaId ? 'selected' : ''}>
							${kat.naziv}</option>
					</c:forEach>
				</select>
			</div>
			<div class="col-md-2 d-flex align-items-end">
				<button type="submit" class="btn btn-primary w-100">Pretrazi</button>
			</div>
		</form>
	</div>

	<div class="row">

		<c:if test="${empty saloni}">
			<div class="col">
				<div class="alert alert-info" role="alert">Nema salona koji
					odgovaraju Vasoj pretrazi.</div>
			</div>
		</c:if>

		<c:forEach var="salon" items="${saloni}">
			<div class="col-lg-4 col-md-6 mb-4">
				<div class="card h-100 shadow-sm">

					<c:choose>
						<c:when test="${not empty salon.putanjaSlike}">
							<img src="<c:url value='${salon.putanjaSlike}'/>"
								class="card-img-top" alt="${salon.naziv}">
						</c:when>
						<c:otherwise>
							<img src="https://via.placeholder.com/400x250?text=Beauty+Salon"
								class="card-img-top" alt="Placeholder">
						</c:otherwise>
					</c:choose>

					<div class="card-body d-flex flex-column">
						<h5 class="card-title">${salon.naziv}</h5>
						<h6 class="card-subtitle mb-2 text-muted">${salon.grad}</h6>

						<div>
							<c:forEach var="kat" items="${salon.kategorije}">
								<span class="badge bg-secondary me-1">${kat.naziv}</span>
							</c:forEach>
						</div>

						<p class="card-text mt-2">${salon.opis}</p>

						<a href="<c:url value='/salon/${salon.id}'/>"
							class="btn btn-primary mt-auto"> Pogledaj detalje </a>
					</div>
				</div>
			</div>
		</c:forEach>
	</div>
</div>

<%@ include file="common/footer.jspf"%>