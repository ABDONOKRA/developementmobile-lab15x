package projet.fst.ma.app.service;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

import projet.fst.ma.app.classes.Etudiant;
import projet.fst.ma.app.util.MySQLiteHelper;

/**
 * Service de gestion des étudiants (Version TP avec support Liste).
 */
public class EtudiantService {

    private final MySQLiteHelper helper;

    public EtudiantService(Context context) {
        this.helper = new MySQLiteHelper(context);
    }

    public void ajouter(Etudiant e) {
        SQLiteDatabase db = this.helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(MySQLiteHelper.KEY_NOM, e.getNom());
        values.put(MySQLiteHelper.KEY_PRENOM, e.getPrenom());
        db.insert(MySQLiteHelper.TABLE_NAME, null, values);
        db.close();
    }

    public Etudiant chercherParId(int id) {
        Etudiant e = null;
        SQLiteDatabase db = this.helper.getReadableDatabase();
        Cursor c = db.query(MySQLiteHelper.TABLE_NAME, 
                new String[]{MySQLiteHelper.KEY_ID, MySQLiteHelper.KEY_NOM, MySQLiteHelper.KEY_PRENOM},
                MySQLiteHelper.KEY_ID + " = ?", new String[]{String.valueOf(id)},
                null, null, null);

        if (c.moveToFirst()) {
            e = new Etudiant();
            e.setId(c.getInt(0));
            e.setNom(c.getString(1));
            e.setPrenom(c.getString(2));
        }
        c.close();
        db.close();
        return e;
    }

    public void supprimer(int id) {
        SQLiteDatabase db = this.helper.getWritableDatabase();
        db.delete(MySQLiteHelper.TABLE_NAME, MySQLiteHelper.KEY_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    public List<Etudiant> listerTout() {
        List<Etudiant> list = new ArrayList<>();
        SQLiteDatabase db = this.helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + MySQLiteHelper.TABLE_NAME, null);

        if (c.moveToFirst()) {
            do {
                Etudiant e = new Etudiant();
                e.setId(c.getInt(0));
                e.setNom(c.getString(1));
                e.setPrenom(c.getString(2));
                list.add(e);
            } while (c.moveToNext());
        }
        c.close();
        db.close();
        return list;
    }
}
