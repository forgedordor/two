package androidx.media;

import defpackage.por;

/* compiled from: PG */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static AudioAttributesImplBase read(por porVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = porVar.b(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = porVar.b(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = porVar.b(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = porVar.b(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void write(AudioAttributesImplBase audioAttributesImplBase, por porVar) {
        porVar.s(audioAttributesImplBase.a, 1);
        porVar.s(audioAttributesImplBase.b, 2);
        porVar.s(audioAttributesImplBase.c, 3);
        porVar.s(audioAttributesImplBase.d, 4);
    }
}
