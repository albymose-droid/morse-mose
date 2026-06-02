package com.example.morse

data class TheorySection(
    val titleEn: String,
    val titleIt: String,
    val categoryEn: String,
    val categoryIt: String,
    val contentEn: String,
    val contentIt: String
)

object MorseTheoryData {
    val sections = listOf(
        TheorySection(
            titleEn = "Introduction to Morse & CW",
            titleIt = "Introduzione al Codice Morse & CW",
            categoryEn = "History & Fundamentals",
            categoryIt = "Storia e Fondamentali",
            contentEn = """
                Morse Code was developed in the 1830s by Samuel Morse and Alfred Vail for electrical telegraphy. 
                In amateur radio (ham radio), Morse code transmissions are referred to as "CW" (Continuous Wave) or A1A emission.
                
                CW is highly prized because of its unmatched efficiency: a CW signal can cut through severe atmospheric static (QRN) and man-made interference (QRM) even at very low output power when other voice modes fail completely. For this reason, Morse code remains a core discipline for emergency radio communications worldwide.
            """.trimIndent(),
            contentIt = """
                Il Codice Morse fu sviluppato negli anni 1830 da Samuel Morse e Alfred Vail per la telegrafia elettrica.
                Nelle radiotrasmissioni amatoriali (radioamatori), le trasmissioni in codice Morse vengono chiamate "CW" (Continuous Wave / Onda Continua) o emissione A1A.
                
                Il CW è molto apprezzato per la sua efficienza senza pari: un segnale CW può penetrare forti disturbi atmosferici (QRN) e interferenze artificiali (QRM) anche con potenze di trasmissione ridottissime, dove la voce fallirebbe del tutto. Per tale ragione, il telegrafismo rappresenta un fondamento della sicurezza e delle emergenze radio.
            """.trimIndent()
        ),
        TheorySection(
            titleEn = "Standard Timing Rules",
            titleIt = "Regole Standard dei Tempi",
            categoryEn = "Fundamentals",
            categoryIt = "Fondamentali",
            contentEn = """
                Morse code timing is defined by a relative proportional "unit of time" (often called a dit or dot duration).
                These precise ratios are tested in modern licensing examinations:
                
                • Dot (.): 1 unit of duration.
                • Dash (-): 3 units of duration (equal to three dots).
                • Element Gap: 1 unit of silence between the dots and dashes within the single character.
                • Character Gap: 3 units of silence between individual letters of a word.
                • Word Gap: 7 units of silence between complete words.
                
                To calculate speed, operators refer to Words Per Minute (WPM). The standard reference word is "PARIS" which contains exactly 50 units of duration. If you transmit PARIS 20 times in a minute, your speed is exactly 20 WPM.
            """.trimIndent(),
            contentIt = """
                I tempi nel codice Morse sono regolati da una "unità di tempo" elementare relativa (chiamata durata del punto).
                Questi precisi rapporti temporali sono frequentemente oggetto di d'esame per la licenza di radiooperatore:
                
                • Punto (.): Durata pari a 1 unità.
                • Linea (-): Durata pari a 3 unità (equivalente a tre punti).
                • Spazio tra elementi: Silenzio lungo 1 unità tra punti e linee dello stesso carattere.
                • Spazio tra caratteri: Silenzio lungo 3 unità tra le singole lettere di una parola.
                • Spazio tra parole: Silenzio lungo 7 unità tra intere parole separate.
                
                Per calcolare la velocità di trasmissione si usa la dicitura WPM (Parole Al Minuto). La parola standard usata come riferimento è "PARIS", che dura esattamente 50 unità. Se trasmetti "PARIS" 20 volte in un minuto, la velocità è esattamente 20 WPM.
            """.trimIndent()
        ),
        TheorySection(
            titleEn = "Essential Ham Q-Codes",
            titleIt = "I Codici Q Fondamentali",
            categoryEn = "Radio Protocols",
            categoryIt = "Protocolli Radio",
            contentEn = """
                Q-Codes are three-letter abbreviations starting with 'Q' used to speed up Morse communications and overcome language barriers. Active ham operators must memorize these for the license exam:
                
                • QRZ ?: Who is calling me? (Without question mark: "You are being called by...")
                • QTH ?: What is your position / coordinates? (Without question mark: "My location is...")
                • QSL ?: Can you acknowledge receipt? (Without question mark: "I acknowledge receipt." Also refers to the physical confirmation postcards called QSL cards)
                • QRM ?: Are you experiencing man-made interference? (Answer: "I am experiencing heavy interference")
                • QRN ?: Are you troubled by atmospheric static noise?
                • QRT ?: Should I stop transmitting? (Answer: "Stop transmitting / I am shutting down my station")
                • QSY ?: Should I change frequency? (Answer: "Changing frequency to...")
                • QSB ?: Is my signal fading? (Answer: "Your signal is fading / experiencing wave-like evanescence")
            """.trimIndent(),
            contentIt = """
                I Codici Q sono abbreviazioni a tre lettere che iniziano con la lettera 'Q', introdotte per accelerare le trasmissioni telegrafiche e superare le barriere linguistiche. Sono argomento d'esame fondamentale per il conseguimento della patente ministeriale:
                
                • QRZ ?: Chi mi chiama? (Senza punto interrogativo: "Siete chiamato da...")
                • QTH ?: Qual è la tua posizione / stazione? (Risposta: "La mia posizione / abitazione è...")
                • QSL ?: Confermi il collegamento? / Mi dai la conferma? (Risposta: "Confermo il collegamento". Indica anche la cartolina cartacea di avvenuto contatto, "Cartolina QSL")
                • QRM ?: Hai interferenze artificiali (rumori di altre stazioni o elettrodomestici)?
                • QRN ?: Sei disturbato da scariche statiche atmosferiche / temporalesche?
                • QRT ?: Devo cessare la trasmissione? (Risposta: "Cesso le trasmissioni / Spengo la stazione")
                • QSY ?: Devo spostarmi di frequenza? (Risposta: "Mi sposto sulla frequenza...")
                • QSB ?: Il mio segnale è soggetto a svanimento (fading)?
            """.trimIndent()
        ),
        TheorySection(
            titleEn = "Standard Prosigns and Abbreviations",
            titleIt = "Prosegni e Abbreviazioni Comuni",
            categoryEn = "Radio Protocols",
            categoryIt = "Protocolli Radio",
            contentEn = """
                In Continuous Wave (CW) conversations, transmitting complete words wastes battery and time. Operators employ procedural signals (prosigns) written with an overline, meaning they are keyed together without character spacing:
                
                • CQ: Calling any station (General call. From French "sécurité" / security).
                • DE: "From" (used before a callsign, e.g. "CQ DE IZ5XYZ" means General Call from station IZ5XYZ).
                • AR: End of message / transmission (keyed together: .-.-.).
                • SK: End of contact / Silent Key (keyed together: ...-.-. Final transmission of a QSO).
                • BT: Break / Equal sign (keyed together: -...-. Used to separate sentences or thoughts).
                • K: "Go ahead" (Invitation to transmit for any station).
                • KN: "Go ahead specifically" (Invitation only to the station currently being worked, others should remain silent).
                • RST: Signal report protocol (Readability 1-5, Strength 1-9, Tone 1-9. Perfect signal is "599").
                • 73: Best regards (Un cordiale saluto).
                • 88: Love and kisses (Baci e abbracci).
            """.trimIndent(),
            contentIt = """
                Nelle conversazioni in CW, trasmettere tutte le lettere per intero richiederebbe molto tempo. I radioamatori impiegano quindi dei "prosegni procedurali" speciali, spesso trasmessi unendo le lettere senza pause interne:
                
                • CQ: Chiamata generale a tutte le stazioni (deriva dal francese "sécurité").
                • DE: "Da" (precede il nominativo, es: "CQ DE IK3ABC" indica Chiamata Generale da parte della stazione IK3ABC).
                • AR: Fine del messaggio / fine trasmissione (segno .-.-. unito).
                • SK: Fine definitivo del collegamento / Fine lavoro (segno ...-.- unito).
                • BT: Separazione / Pausa (corrisponde al segno dell'uguale = -...- unito. Usato per dividere frasi e pensieri).
                • K: "Passo" (Invito a trasmettere rivolto a chiunque sia in ascolto).
                • KN: "Passo specifico" (Invito a trasmettere rivolto solo ed esclusivamente alla stazione con cui si è in contatto).
                • RST: Codice di rapporto del segnale (Readability da 1 a 5, Strength da 1 a 9, Tone da 1 a 9. Un segnale ottimo viene referenziato come "599").
                • 73: Un cordiale saluto / I migliori saluti.
                • 88: Baci e abbracci (usato amichevolmente o con familiari).
            """.trimIndent()
        ),
        TheorySection(
            titleEn = "How the Italian & General Ham Exams Work",
            titleIt = "Come Funziona l'Esame Ministeriale",
            categoryEn = "Licensing Exam",
            categoryIt = "Sillabo d'Esame",
            contentEn = """
                Amateur radio licenses worldwide require passing a technical and regulatory exam. 
                While active Morse speed exams are now mostly optional in several under-treaty nations, questions regarding Morse code parameters, WPM, the phonetic spelling, Q-codes, and core band limits are mandatory:
                
                • Band Classifications: Hams must know which frequencies allow Morse CW. Usually, the lowest segment of each HF allocation is reserved exclusively for telegraphy (CW), where narrower filter bandwidths (e.g. 250Hz - 500Hz) prevent congestion.
                • Call Sign Formats: Operators must recognize country prefixes (e.g., prefix 'I', 'IK', 'IZ', 'IU' for Italy, 'W', 'W6', 'K' for the US, 'DL' for Germany, 'G' for United Kingdom).
                • Code Conversion: Visual question cards during written exams can show dot-dash sequences and ask you for letters, or Vice Versa. Use the training grids and quizzes in this application to secure these free exam points!
            """.trimIndent(),
            contentIt = """
                Il conseguimento della patente ministeriale ordinaria di stazione radioamatoriale prevede il superamento di una prova scritta a quiz di stampo tecnico e normativo.
                Anche se l'esame pratico di telegrafia attiva a orecchio è diventato facoltativo in molte nazioni (tra cui l'Italia), i quiz normativi contengono costantemente domande relative al Codice Morse:
                
                • Divisione delle Band: È fondamentale sapere dove si può fare CW. Di norma, la porzione iniziale più bassa di ogni banda HF (onde corte) è dedicata per legge unicamente al CW (es. 7000-7040 kHz nei 40 metri), data la sua larghezza di banda strettissima (circa 200 Hz).
                • Prefissi Internazionali: Bisogna riconoscere i prefissi dei paesi (es. 'I', 'IK', 'IZ', 'IU', 'IQ' per l'Italia; 'W', 'K', 'N' per gli Stati Uniti; 'DL' per la Germania; 'F' per la Francia).
                • Domande Codificate: La prova d'esame può contenere quesiti visuali con sequenze di punti e linee da decodificare o abbreviazioni operative da abbinare. Usa la sessione quiz di questa app per garantirti queste risposte corrette!
            """.trimIndent()
        )
    )
}
