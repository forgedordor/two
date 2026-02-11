package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cpma extends RuntimeException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cpma() {
        super("Response does not contain a status for each requested participant");
        Optional.empty();
    }

    public cpma(String str, String str2) {
        super(str2);
        Optional.of(str);
    }
}
