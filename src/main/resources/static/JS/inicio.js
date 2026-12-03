
const btnCargarMas = document.querySelector('#cargar-mas');
const productos = document.querySelectorAll('.box-container .box');
let visibles = 4;

if (btnCargarMas) {
    
    if (productos.length <= visibles) {
        btnCargarMas.style.display = 'none';
    }

    btnCargarMas.addEventListener('click', () => {
        for (let i = visibles; i < visibles + 4 && i < productos.length; i++) {
            productos[i].style.display = 'flex';
        }
        visibles += 4;
        if (visibles >= productos.length) {
            btnCargarMas.style.display = 'none';
        }
    });
}


const menuCheckbox = document.getElementById('menu');
document.querySelectorAll('.navbar a').forEach(link => {
    link.addEventListener('click', () => {
        if (menuCheckbox) menuCheckbox.checked = false;
    });
});
s