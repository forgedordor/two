package defpackage;

import java.security.KeyPair;

/* compiled from: PG */
/* loaded from: classes4.dex */
abstract class dwkn extends dwjt {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwjt
    public KeyPair a() {
        throw new UnsupportedOperationException(b() != 1 ? "ECDSA" : "MISSING");
    }
}
