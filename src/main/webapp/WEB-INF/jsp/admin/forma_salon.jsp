<%@ include file="../common/header.jspf"%>

<div class="row justify-content-center">
	<div class="col-md-10 col-lg-8">

		<c:choose>
			<c:when test="${empty salon.id}">
				<h2>Dodaj novi salon</h2>
			</c:when>
			<c:otherwise>
				<h2>Izmeni salon: ${salon.naziv}</h2>
			</c:otherwise>
		</c:choose>

		<div class="card card-body bg-light">
			<form:form modelAttribute="salon" action="/admin/salon/sacuvaj"
				method="post">

				<form:hidden path="id" />

				<div class="row">
					<div class="col-md-8 mb-3">
						<label for="naziv" class="form-label">Naziv salona</label>
						<form:input path="naziv" cssClass="form-control" id="naziv"
							required="true" />
					</div>
					<div class="col-md-4 mb-3">
						<label for="grad" class="form-label">Grad</label>
						<form:input path="grad" cssClass="form-control" id="grad"
							required="true" />
					</div>
				</div>

				<div class="row">
					<div class="col-md-8 mb-3">
						<label for="adresa" class="form-label">Adresa</label>
						<form:input path="adresa" cssClass="form-control" id="adresa"
							required="true" />
					</div>
					<div class="col-md-4 mb-3">
						<label for="telefon" class="form-label">Telefon</label>
						<form:input path="telefon" cssClass="form-control" id="telefon" />
					</div>
				</div>

				<div class="mb-3">
					<label for="opis" class="form-label">Opis</label>
					<form:textarea path="opis" cssClass="form-control" id="opis"
						rows="4" />
				</div>

				<div class="mb-3">
					<label for="putanjaSlike" class="form-label">Putanja do
						slike (URL)</label>
					<form:input path="putanjaSlike" cssClass="form-control"
						id="putanjaSlike" />
				</div>

				<div class="mb-3">
					<label for="kategorije" class="form-label">Kategorije
						salona</label>
					<p class="text-muted small">Drzite CTRL (ili Command na Mac-u)
						da odaberete vise kategorija.</p>
					<form:select path="kategorije" cssClass="form-select"
						id="kategorije" multiple="true" size="5">
						<form:options items="${sveKategorije}" itemLabel="naziv"
							itemValue="id" />
					</form:select>
				</div>

				<button type="submit" class="btn btn-success">Sacuvaj salon</button>
				<a href="<c:url value="/admin"/>" class="btn btn-secondary">Odustani</a>

			</form:form>
		</div>
	</div>
</div>

<%@ include file="../common/footer.jspf"%>