from django.shortcuts import render

def home(request):
    contexto = {
        'nombre': 'Jorge',
        'asignaturas': ['Python', 'Despliegue', 'servidor', 'Base de datos'],
        'aprobado': True,
    }
    return render(request, 'inicio/home.html', contexto)

def sobre(request):
    return render(request, 'inicio/sobre.html', {'nombre': 'Jorge Toro'})