package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtsn implements eora {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        durt.b("%s: Succeeded commitToFlagSnapshot.", "MobileDataDownloadBuilder");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        durt.o("%s: Failed to commitToFlagSnapshot: %s", "MobileDataDownloadBuilder", th);
    }
}
