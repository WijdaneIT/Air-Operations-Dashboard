import pandas as pd
import sqlite3
import os

# --- CONFIGURATION ---
NOM_CSV = 'flights.csv'          
NOM_DB = 'aviation_ops.db'   

def nettoyer_et_charger():
    print("--- 🚀 Démarrage du script de nettoyage ---")

    # 1. Vérifier si le CSV est là
    if not os.path.exists(NOM_CSV):
        print(f"❌ ERREUR : Je ne trouve pas le fichier '{NOM_CSV}'.")
        print("👉 Vérifie qu'il est bien dans le même dossier que ce script.")
        return

    # 2. Connexion à la base de données
    print(f"🔌 Connexion à la base '{NOM_DB}'...")
    conn = sqlite3.connect(NOM_DB)
    cursor = conn.cursor()

    try:
        # 3. Création de la table 'vols'
        cursor.execute("DROP TABLE IF EXISTS vols")
        cursor.execute("""
        CREATE TABLE vols (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            numero_vol TEXT,
            date_vol TEXT,
            aeroport_depart TEXT,
            aeroport_arrivee TEXT,
            retard_minutes INTEGER,
            distance_km INTEGER
        );
        """)
        print("✅ Table 'vols' créée (vide).")

        # 4. Chargement et Nettoyage avec Pandas
        print(f"⏳ Lecture et nettoyage du fichier '{NOM_CSV}'...")

        # --- CORRECTION: Mapping des noms de colonnes basés sur votre en-tête ---
        colonnes_a_renommer = {
            'flight': 'numero_vol',
            'origin': 'aeroport_depart',
            'dest': 'aeroport_arrivee',
            'arr_delay': 'retard_minutes',
            'distance': 'distance_km'
        }

        # Liste complète des colonnes à lire, y compris celles pour la construction de la date
        colonnes_a_lire = list(colonnes_a_renommer.keys()) + ['year', 'month', 'day']

        df = pd.read_csv(NOM_CSV, usecols=colonnes_a_lire)

        # On renomme les colonnes
        df = df.rename(columns=colonnes_a_renommer)

        # --- AJOUT: Construction de la colonne 'date_vol' (YYYY-MM-DD) ---
        df['date_vol'] = df['year'].astype(str) + '-' + \
                         df['month'].astype(str).str.zfill(2) + '-' + \
                         df['day'].astype(str).str.zfill(2)
        
        # On supprime les colonnes intermédiaires
        df = df.drop(columns=['year', 'month', 'day'])
        # Sélectionne 5000 lignes au hasard
        df = df.sample(n=5000, random_state=42)
        # --- LE NETTOYAGE ---
        df['retard_minutes'] = df['retard_minutes'].fillna(0) # 1. Missing Values -> 0
        df['retard_minutes'] = df['retard_minutes'].astype(int) # 2. Convertir en entier
        df['distance_km'] = df['distance_km'].astype(int) # 3. Distance en entier

        # 4. Suppression des lignes vides
        df = df.dropna(subset=['numero_vol', 'date_vol', 'aeroport_depart'])
        
        print(f"✨ Données propres ! {len(df)} vols prêts à être insérés.")

        # 5. Enregistrement dans la base de données
        df.to_sql('vols', conn, if_exists='append', index=False)
        
        print("🎉 TERMINE ! La base est prête.")

    except ValueError as e:
        print(f"❌ Erreur de colonne : {e}")
        print("Vérifie les en-têtes du CSV.")
    except Exception as e:
        print(f"❌ Une erreur inattendue est survenue : {e}")

    finally:
        conn.close()
        # NOTE: J'ai retiré le input("Appuie sur Entrée pour fermer...") pour le VM.

if __name__ == "__main__":
    nettoyer_et_charger()