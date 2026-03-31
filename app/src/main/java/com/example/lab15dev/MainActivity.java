package com.example.lab15dev;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import projet.fst.ma.app.classes.Etudiant;
import projet.fst.ma.app.service.EtudiantService;

/**
 * Version Hybride : Interface du Lab originale + Liste de visualisation.
 */
public class MainActivity extends AppCompatActivity {

    private EditText champNom, champPrenom, champId;
    private Button btnAjouter, btnRechercher, btnSupprimer;
    private TextView txtResultat;
    private ListView listEtudiants;

    private EtudiantService service;
    private ArrayAdapter<Etudiant> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        service = new EtudiantService(this);
        initViews();
        rafraichirListe();
        setupListeners();
    }

    private void initViews() {
        champNom = findViewById(R.id.edit_nom);
        champPrenom = findViewById(R.id.edit_prenom);
        champId = findViewById(R.id.edit_id);
        btnAjouter = findViewById(R.id.btn_ajouter);
        btnRechercher = findViewById(R.id.btn_rechercher);
        btnSupprimer = findViewById(R.id.btn_supprimer);
        txtResultat = findViewById(R.id.txt_resultat);
        listEtudiants = findViewById(R.id.list_etudiants);
    }

    private void setupListeners() {
        // AJOUTER
        btnAjouter.setOnClickListener(v -> {
            String n = champNom.getText().toString().trim();
            String p = champPrenom.getText().toString().trim();
            if (!n.isEmpty() && !p.isEmpty()) {
                service.ajouter(new Etudiant(n, p));
                viderChamps();
                rafraichirListe();
                Toast.makeText(this, "Étudiant ajouté !", Toast.LENGTH_SHORT).show();
            }
        });

        // RECHERCHER
        btnRechercher.setOnClickListener(v -> {
            String idStr = champId.getText().toString().trim();
            if (!idStr.isEmpty()) {
                Etudiant e = service.chercherParId(Integer.parseInt(idStr));
                if (e != null) {
                    txtResultat.setText("Trouvé : " + e.getNom() + " " + e.getPrenom());
                } else {
                    txtResultat.setText("Aucun étudiant avec cet ID.");
                }
            }
        });

        // SUPPRIMER
        btnSupprimer.setOnClickListener(v -> {
            String idStr = champId.getText().toString().trim();
            if (!idStr.isEmpty()) {
                service.supprimer(Integer.parseInt(idStr));
                txtResultat.setText("");
                champId.setText("");
                rafraichirListe();
                Toast.makeText(this, "Étudiant supprimé !", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void rafraichirListe() {
        List<Etudiant> etudiants = service.listerTout();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, etudiants);
        listEtudiants.setAdapter(adapter);
    }

    private void viderChamps() {
        champNom.setText("");
        champPrenom.setText("");
    }
}
