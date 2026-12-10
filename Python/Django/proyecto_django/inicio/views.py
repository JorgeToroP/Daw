from django.http import HttpResponse

def home(request):
    return HttpResponse("<h1>¡Hola, Django!</h1><p>Mi primera página con Django.</p>")