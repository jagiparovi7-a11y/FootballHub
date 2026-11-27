# FootballHub
Қазақша Android футбол анықтамалығы. Матчтар мен кесте — демо, live API жоқ.
## Іске қосу
Android Studio → Open → FootballHub. JDK 17, SDK 35, Gradle 8.9 қажет. Gradle wrapper бұл архивте жоқ: Android Studio Gradle settings арқылы local Gradle 8.9 таңдаңыз немесе орнатылған Gradle арқылы `gradle wrapper --gradle-version 8.9` орындаңыз. Sync, Run.
## №8
Debug/staging/release конфигурациялары бар. API мекенжайлары үлгі ретінде берілген, желіге сұраныс жоқ. Build > Generate Signed Bundle / APK арқылы өз keystore файлыңызды жасаңыз. Release APK/AAB, mapping.txt сақтаңыз. GitHub репозиторийіне push жасаңыз, Actions нәтижесін тексеріңіз, Releases арқылы APK жариялаңыз. Firebase, CD secrets, нақты дүкен rollout және тест нәтижелері әлі орындалмаған.
