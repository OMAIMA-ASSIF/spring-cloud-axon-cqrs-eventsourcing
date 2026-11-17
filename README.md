Absence de CommandHandler : 

## test avec swagger doc : 

![img.png](img.png)
![img_1.png](img_1.png)

Ajout de CommandHandler et EventSourcingHandler :

![img_2.png](img_2.png)

REMARQUE : id de l'aggregat ne peut pas etre null => correction :

![img_3.png](img_3.png)

Observation de db h2 : 

c est pour faiciliter la cuisine interne de axon

![img_4.png](img_4.png)

DOMAIN_EVENT_ENTRY : la table qui represente l'event store

![img_5.png](img_5.png)

le PAYLOAD : les informations sur les evenements

![img_6.png](img_6.png)

Serialisation format json : 

![img_7.png](img_7.png) 

switcher vers PostgresSQL 

![img_8.png](img_8.png)