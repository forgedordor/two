package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drxg extends drxi {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private drxg(ejwi ejwiVar, drxj drxjVar) {
        super(ejwiVar, drxjVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static drxg b() {
        drxg drxgVar = new drxg(ejud.a, drxj.a);
        super.c("");
        return drxgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.drxi
    public final /* bridge */ /* synthetic */ Object a(final String str) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Item is empty");
        }
        if (str.charAt(str.length() - 1) != '*') {
            return new ejwm() { // from class: drxf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejwm
                public final boolean a(Object obj) {
                    return ((String) obj).equals(str);
                }
            };
        }
        final String strSubstring = str.substring(0, str.length() - 1);
        return new ejwm() { // from class: drxe
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejwm
            public final boolean a(Object obj) {
                return ((String) obj).startsWith(strSubstring);
            }
        };
    }
}
