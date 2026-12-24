package ezek.ezekstranslator.structs

data class Lang(
    val code        : String, // ISO language code
    val displayName : String  // Name language is referred to as in UI
);

// global const
val AutoLang : Lang = Lang("auto", "Detect Language");
