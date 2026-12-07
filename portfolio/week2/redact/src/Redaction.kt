// COMP2850 Portfolio: Week 2
// Function to redact sensitive information in a string
fun redact(input: String, marker: String, replace: Char = 'X'): String{
    val markerLength = marker.length
    val replaceString = replace.toString()
    val replaced = replaceString.repeat(markerLength)
    
    val output = input.replace(marker, replaced)
    
    return output
}