<%@ include file="../common/header.jspf"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<div class="row justify-content-center">
	<div class="col-md-8 col-lg-6">

		<c:choose>
			<c:when test="${empty kategorija.id}">
				<h2>Dodaj novu kategoriju</h2>
			</c:when>
			<c:otherwise>
				<h2>Izmeni kategoriju: ${kategorija.naziv}</h2>
			</c:otherwise>
		</c:choose>

		<div class="card card-body bg-light">
			<form:form modelAttribute="kategorija"
				action="/admin/kategorija/sacuvaj" method="post">

				<form:hidden path="id" />

				<div class="mb-3">
					<label for="naziv" class="form-label">Naziv kategorije</label>
					<form:input path="naziv" cssClass="form-control" id="naziv"
						required="true" />
				</div>

				<div class="mb-3">
					<label for="opis" class="form-label">Opis</label>
					<form:textarea path="opis" cssClass="form-control" id="opis"
						rows="3" />
				</div>

				<button type="submit" class="btn btn-success">Sacuvaj
					kategoriju</button>
				<a href="<c:url value="/admin"/>" class="btn btn-secondary">Odustani</a>

			</form:form>
		</div>
	</div>
</div>

<%@ include file="../common/footer.jspf"%>