Ce lab démontre comment débuter avec Android Studio. 
On se familiarise avec le concept de Toast ainsi 
qu'on manipule la liaison entre le fichier XML 
(activity_main.xml) et le fichier Java (MainActivity.java).

Ce TP consiste à créer un bouton Toast qui affiche 
un message de bienvenue pendant une durée courte, 
ainsi qu'un autre bouton qui sert à incrémenter 
le nombre affiché à l'écran.

1/Dans le fichier activity_main.xml, on crée les boutons :
    <!--  Afficher le Toast -->
    <Button
        android:id="@+id/ToastButton"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginBottom="13dp"
        android:text="@string/toast" />


    <!-- Afficher la valeur du compteur -->
    <TextView
        android:id="@+id/TextCounter"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginBottom="24dp"
        android:text="@string/count"
        android:textSize="200dp" />


    <!-- Bouton pour incrémenter le compteur -->
    <Button
        android:id="@+id/IncrementButton"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="@string/increment" />    



2/Dans le fichier java on définit la logique de l'application, on donne un sens aux bouttons définis préalablement dans le fichier XML: 
        // Lorsque l'utilisateur clique sur "Afficher un message"
        toastButton.setOnClickListener(v -> {
            Toast.makeText(this, "Bienvenue sur android !", Toast.LENGTH_SHORT).show();
        });

        // Lorsque le user clique sur "Incrémenter le compteur"
        incrementButton.setOnClickListener(v -> {
            counter++;
            textCounter.setText(String.valueOf(counter)); // afficher la nouvelle valeur
        });
Finalement on obtient le résultat suivant : 
![1](https://github.com/user-attachments/assets/ce018fb1-b146-4c76-9c03-5b3c485d9a16)
![2](https://github.com/user-attachments/assets/d78d7678-a5ae-45df-820b-0efdc136267f)

