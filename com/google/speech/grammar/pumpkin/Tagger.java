package com.google.speech.grammar.pumpkin;

import defpackage.exwq;
import java.util.logging.Logger;

/* compiled from: PG */
/* loaded from: classes2.dex */
public class Tagger {
    public static final Logger a = Logger.getLogger(Tagger.class.getName());
    public long b;
    private final Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Tagger(exwq exwqVar) {
        byte[] byteArray = exwqVar.toByteArray();
        this.c = new Object();
        this.b = nativeConstruct(byteArray);
    }

    private static native long nativeConstruct(byte[] bArr);

    private static native void nativeDelete(long j);

    public static native byte[] nativeTagAndGetNBest(long j, long j2, long j3, String str, int i);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void finalize() {
        synchronized (this.c) {
            long j = this.b;
            if (j != 0) {
                nativeDelete(j);
                this.b = 0L;
            }
        }
    }
}
