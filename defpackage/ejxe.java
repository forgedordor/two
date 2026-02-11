package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ejxe extends ejxi {
    final /* synthetic */ String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ejxe(ejxk ejxkVar, CharSequence charSequence, String str) {
        super(ejxkVar, charSequence);
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejxi
    public final int b(int i) {
        return i + this.b.length();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        r8 = r8 + 1;
     */
    @Override // defpackage.ejxi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(int i) {
        CharSequence charSequence = this.c;
        String str = this.b;
        int length = str.length();
        int length2 = charSequence.length() - length;
        while (i <= length2) {
            for (int i2 = 0; i2 < length; i2++) {
                if (charSequence.charAt(i2 + i) != str.charAt(i2)) {
                    break;
                }
            }
            return i;
        }
        return -1;
    }
}
