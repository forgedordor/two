package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class efsg {
    private static final efte c = new efte("FooterBarMixinMetrics");
    public String a = "Unknown";
    public String b = "Unknown";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(String str, boolean z) {
        if (!"VisibleUsingXml".equals(str) && !"Visible".equals(str) && !"Invisible".equals(str)) {
            c.f("Illegal visibility state: ".concat(String.valueOf(str)));
        }
        return z ? "Invisible".equals(str) ? "Invisible_to_Visible" : str : "VisibleUsingXml".equals(str) ? "VisibleUsingXml_to_Invisible" : "Visible".equals(str) ? "Visible_to_Invisible" : str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String d(boolean z, boolean z2) {
        return z ? true != z2 ? "Visible" : "VisibleUsingXml" : "Invisible";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(boolean z, boolean z2) {
        this.a = this.a.equals("Unknown") ? d(z, z2) : this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(boolean z, boolean z2) {
        this.b = this.b.equals("Unknown") ? d(z, z2) : this.b;
    }
}
