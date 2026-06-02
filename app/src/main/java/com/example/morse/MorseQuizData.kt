package com.example.morse

data class QuizQuestion(
    val id: Int,
    val questionEn: String,
    val questionIt: String,
    val optionsEn: List<String>,
    val optionsIt: List<String>,
    val correctAnswerIndex: Int,
    val explanationEn: String,
    val explanationIt: String
)

object MorseQuizData {
    val questions = listOf(
        QuizQuestion(
            id = 1,
            questionEn = "In Morse code timing rules, what is the length of a dash relative to a dot?",
            questionIt = "Nelle regole dei tempi Morse, qual è la durata di una linea rispetto al punto?",
            optionsEn = listOf("A dash is twice as long as a dot", "A dash is three times as long as a dot", "A dash is four times as long as a dot", "A dash has the same length as a dot"),
            optionsIt = listOf("La linea dura il doppio del punto", "La linea dura tre volte il punto", "La linea dura quattro volte il punto", "La linea ha la stessa identica durata del punto"),
            correctAnswerIndex = 1,
            explanationEn = "Standard Morse rules dictate that a dash is exactly three times the duration of a dot (1:3 ratio).",
            explanationIt = "Le regole internazionali stabiliscono che una linea d'onda dura esattamente tre volte la durata di un singolo punto (rapporto 1:3)."
        ),
        QuizQuestion(
            id = 2,
            questionEn = "Which of the following Q-Codes is used to ask / state the station location?",
            questionIt = "Quale dei seguenti Codici Q viene utilizzato per chiedere o indicare la posizione della propria stazione?",
            optionsEn = listOf("QRZ", "QSL", "QTH", "QRM"),
            optionsIt = listOf("QRZ", "QSL", "QTH", "QRM"),
            correctAnswerIndex = 2,
            explanationEn = "QTH means 'My location is...' or when followed by a question mark, asks 'What is your location?'.",
            explanationIt = "QTH indica la locazione/posizione geografica fisica della stazione radioamatoriale a cui ci si riferisce."
        ),
        QuizQuestion(
            id = 3,
            questionEn = "What does the procedural signal (prosign) 'CQ' mean when transmitted?",
            questionIt = "Cosa significa il prosegno procedurale 'CQ' quando viene trasmesso in telegrafia?",
            optionsEn = listOf("Callsign Query: Asking for caller's name", "Close contact Quest: Searching for nearby operators", "General call to any station", "Clear Quality: Signal is crystal clear"),
            optionsIt = listOf("Callsign Query: Richiesta del nominativo", "Close contact Quest: Ricerca di operatori vicini", "Chiamata generale a tutte le stazioni", "Clear Quality: Il segnale è perfettamente pulito"),
            correctAnswerIndex = 2,
            explanationEn = "'CQ' is the international call sign used to transmit a general call to any station willing to establish a radio contact.",
            explanationIt = "'CQ' è la sigla convenzionale per effettuare una chiamata generale aperta a qualsiasi stazione che voglia rispondere."
        ),
        QuizQuestion(
            id = 4,
            questionEn = "What is the standard spacing (silence) between letters/characters of the same word?",
            questionIt = "Qual è la spaziatura di silenzio standard tra le lettere (caratteri) di una stessa parola?",
            optionsEn = listOf("1 unit of time", "3 units of time", "5 units of time", "7 units of time"),
            optionsIt = listOf("1 unità di tempo", "3 unità di tempo", "5 unità di tempo", "7 unità di tempo"),
            correctAnswerIndex = 1,
            explanationEn = "While dots/dashes in a single letter are separated by 1 silent unit, complete characters/letters are separated by 3 units of silence.",
            explanationIt = "Mentre i punti e linee dello stesso carattere distano 1 unità di silenzio, il distacco tra lettere complete è pari a 3 unità."
        ),
        QuizQuestion(
            id = 5,
            questionEn = "Which word is traditionally utilized to calibrate and test WPM (Words Per Minute) speeds?",
            questionIt = "Quale parola viene tradizionalmente utilizzata per calcolare e calibrare la velocità di trasmissione in WPM?",
            optionsEn = listOf("RADIO", "MORSE", "PARIS", "HELLO"),
            optionsIt = listOf("RADIO", "MORSE", "PARIS", "HELLO"),
            correctAnswerIndex = 2,
            explanationEn = "The reference word 'PARIS' consists of exactly 50 elemental units, making WPM calculation extremely uniform.",
            explanationIt = "La parola standard 'PARIS' è adoperata come riferimento perché è formata precisamente da 50 unità temporali comprensive di spazi."
        ),
        QuizQuestion(
            id = 6,
            questionEn = "Decode this visual Morse sequence: ' - . . '",
            questionIt = "Decodifica visivamente la seguente sequenza di codice Morse: ' - . . '",
            optionsEn = listOf("Letter B", "Letter D", "Letter F", "Letter G"),
            optionsIt = listOf("Lettera B", "Lettera D", "Lettera F", "Lettera G"),
            correctAnswerIndex = 1,
            explanationEn = "Dash-dot-dot (-..) corresponds to the Letter D. (B is -..., F is ..-., G is --.)",
            explanationIt = "Linea-punto-punto (-..) corrisponde alla lettera D. (La B è -..., la F è ..-., la G è --.)"
        ),
        QuizQuestion(
            id = 7,
            questionEn = "Which Q-Code is used to inquire 'Who is calling me?' during a QSO?",
            questionIt = "Quale Codice Q significa 'Chi mi chiama?' o viene usato per chiedere chi stia trasmettendo?",
            optionsEn = listOf("QSL", "QRZ", "QRN", "QRT"),
            optionsIt = listOf("QSL", "QRZ", "QRN", "QRT"),
            correctAnswerIndex = 1,
            explanationEn = "QRZ? means 'Who is calling me?'. Hams use it frequently when they hear a partial signal but miss the callsign.",
            explanationIt = "QRZ? indica proprio la richiesta di identificazione: 'Chi mi sta chiamando?'."
        ),
        QuizQuestion(
            id = 8,
            questionEn = "What is the meaning and code of the prosign 'SK'?",
            questionIt = "Cosa significa il prosegno procedurale 'SK' trasmesso dai radioamatori?",
            optionsEn = listOf("Send Key (.--.), meaning ready to transmit", "Silent Key (...-.-), representing the end of contact/session", "Signal Keen (.-.-.), meaning excellent clear audio", "Start Keying (-.-.-), meaning start of contact"),
            optionsIt = listOf("Send Key (.--.), pronto a trasmettere", "Silent Key (...-.-), indica la conclusione del contatto telegrafico", "Signal Keen (.-.-.), segnale limpido in ricezione", "Start Keying (-.-.-), inizio dei messaggi"),
            correctAnswerIndex = 1,
            explanationEn = "SK (Silent Key, keyed as ...-.-) denotes the absolute end of work or contact between stations.",
            explanationIt = "SK (Silent Key, trasmesso unito ...-.-) rappresenta la chiusura definitiva del QSO, cioè la fine dei messaggi con quell'operatore."
        ),
        QuizQuestion(
            id = 9,
            questionEn = "Which phonetic word corresponds to the Letter 'M' in the standard ICAO/ITU alphabet?",
            questionIt = "Quale parola fonetica corrisponde alla lettera 'M' nell'alfabeto ICAO/ITU standard?",
            optionsEn = listOf("Milano", "Montreal", "Mike", "Mexico"),
            optionsIt = listOf("Milano", "Montreal", "Mike", "Mexico"),
            correctAnswerIndex = 2,
            explanationEn = "'Mike' is the standard international phonetic word for letter M.",
            explanationIt = "'Mike' è la denominazione standard internazionale stabilita dall'ICAO/ITU per indicare la lettera M."
        ),
        QuizQuestion(
            id = 10,
            questionEn = "In Italian radio exams, what does the 'QSL CARDS' postcard represent?",
            questionIt = "Negli esami radioamatoriali, cosa rappresentano le cartoline di conferma 'QSL'?",
            optionsEn = listOf("A license tax payment receipt", "An operating manual checklist", "A physical or digital card confirming a successful contact", "A fine ticket for broadcasting music"),
            optionsIt = listOf("La ricevuta di pagamento della tassa governativa", "Un foglio di istruzioni del computer di bordo", "Una cartolina (cartacea o digitale) che documenta l'avvenuto collegamento radio", "Un verbale di sanzione per trasmissione impropria di musica"),
            correctAnswerIndex = 2,
            explanationEn = "QSL cards serve as tangible physical or electronic certificates confirming that a specific two-way QSO successfully occurred.",
            explanationIt = "La cartolina QSL è il documento compilato dai radioamatori per confermare per iscritto i dettagli di un avvenuto contatto bilaterale."
        ),
        QuizQuestion(
            id = 11,
            questionEn = "How is the prosign 'AR' (End of Transmission/Message) graphically keyed?",
            questionIt = "In quale modo viene trasmesso visivamente o fisicamente il prosegno 'AR' (Fine del messaggio)?",
            optionsEn = listOf(" . - . - . ", " - . - . - ", " . . . - . ", " - - - . . "),
            optionsIt = listOf(" . - . - . ", " - . - . - ", " . . . - . ", " - - - . . "),
            correctAnswerIndex = 0,
            explanationEn = "AR is keyed together as '.-.-.' - combined from components A (.-) and R (.-.).",
            explanationIt = "AR viene telegrafato unito come '.-.-.', combinando i tratti di A (.-) e di R (.-.) senza alcuna pausa tra di essi."
        ),
        QuizQuestion(
            id = 12,
            questionEn = "Which portion of High Frequency (HF) amateur bands is legally reserved exclusively for CW/Morse?",
            questionIt = "Quale porzione delle bande radioamatoriali ad onde corte (HF) è riservata per legge al CW/Morse?",
            optionsEn = listOf("The absolute highest segment of the band", "The absolute lowest segment of the band", "The exact center point of the band", "No specific segment is reserved"),
            optionsIt = listOf("La porzione terminale più alta della banda", "La porzione iniziale più bassa della banda (es. 7000-7040 kHz)", "La frequenza centrale esatta della banda", "Nessuna porzione, è possibile trasmettere ovunque"),
            correctAnswerIndex = 1,
            explanationEn = "To protect narrow-bandwidth telegrafy from wide SSB voice channels, CW is reserved the lowest segment of HF bands.",
            explanationIt = "Il piano di ripartizione delle frequenze IARU riserva sempre la parte iniziale bassa delle bande HF al solo CW, poiché segnali stretti non devono essere disturbati dalla fonia."
        ),
        QuizQuestion(
            id = 13,
            questionEn = "What does the abbreviation '73' stand for in Morse/amateur communications?",
            questionIt = "Cosa esprime l'abbreviazione numerica '73' usata universalmente via radio?",
            optionsEn = listOf("Good luck", "Best regards / greetings", "Ready to change frequency", "Request for urgent signal check"),
            optionsIt = listOf("In bocca al lupo", "Un cordiale saluto / I migliori saluti", "Pronto a cambiare frequenza", "Richiesta urgente di controllo segnale"),
            correctAnswerIndex = 1,
            explanationEn = "'73' is the traditional telegraphic greeting meaning 'Best regards' or 'Greetings'.",
            explanationIt = "'73' è l'abbreviazione numerica d'origine telegrafica che esprime 'cordiali saluti', usata alla fine di ogni QSO."
        ),
        QuizQuestion(
            id = 14,
            questionEn = "Which Q-code is sent when experiencing atmospheric static or thunderstorm receiver cracks?",
            questionIt = "Quale Codice Q identifica i disturbi dovuti alle scariche statiche dell'atmosfera o temporali?",
            optionsEn = listOf("QRM", "QRN", "QSY", "QSB"),
            optionsIt = listOf("QRM", "QRN", "QSY", "QSB"),
            correctAnswerIndex = 1,
            explanationEn = "QRN stands for atmospheric or natural static noise. QRM stands for man-made interference.",
            explanationIt = "QRN è usato per il rumore statico di natura atmosferica/naturale. QRM per rumori generati da apparecchi elettrici o trasmettitori d'uomo."
        ),
        QuizQuestion(
            id = 15,
            questionEn = "What speed spacing represents the standard silence duration between complete words?",
            questionIt = "Quale durata di silenzio spaziatore spetta allo stacco completo tra due intere parole?",
            optionsEn = listOf("3 units of time", "5 units of time", "7 units of time", "10 units of time"),
            optionsIt = listOf("3 unità di tempo", "5 unità di tempo", "7 unità di tempo", "10 unità di tempo"),
            correctAnswerIndex = 2,
            explanationEn = "The gap between words is standardized at 7 units of element silence.",
            explanationIt = "La spaziatura tra parole diverse è pari a 7 unità elementari di silenzio."
        )
    )
}
