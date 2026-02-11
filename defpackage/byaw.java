package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class byaw implements ausk {
    private static final eksp a = eksp.c("BugleSearch");
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byaw(fcsu fcsuVar) {
        this.b = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ausk
    public final void a() {
        eksl ekslVar = (eksl) a.h();
        ekslVar.X(bxze.g, "IcingFiSettingsDataListener");
        ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/datamodel/search/worker/IcingFiSettingsDataListener", "onRestoreComplete", 40, "IcingFiSettingsDataListener.java")).q("Queues icing index rebuild work item.");
        ((bybn) this.b.b()).a();
    }
}
