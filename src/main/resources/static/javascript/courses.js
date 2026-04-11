$(document).ready(function () {
    const inputDuration = $('#duration');
    const durationErrorText = $('#durationErrorText');

    inputDuration.on('input', function () {
        const value = $(this).val().trim();
        const duration = parseInt(value);

        $(this).removeClass('is-invalid is-valid');
        durationErrorText.removeClass('d-block').addClass('d-none');
        durationErrorText.text('');

        if (value === "") return;

        if (isNaN(duration) || duration <= 0) {
            $(this).addClass('is-invalid').removeClass('is-valid');
            durationErrorText.text('⚠️ Ingrese una cantidad mayor a 0.');
            durationErrorText.removeClass('d-none').addClass('d-block');
            return;
        }

        $(this).addClass('is-valid');
    });
});