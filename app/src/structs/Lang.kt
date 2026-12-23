package ezek.ezekstranslator.structs

data class Lang(
    code        : String, // ISO language code
    displayName : String  // Name language is referred to as in UI
);

// global const
const val AutoLang : Lang = Lang("auto", "Detect Language");
