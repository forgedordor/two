package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
final /* synthetic */ class ehjr extends fdbo implements fdat {
    public static final ehjr a = new ehjr();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ehjr() {
        super(2, ehjj.class, "<init>", "<init>(Ljava/util/Map;Lcom/google/apps/tiktok/experiments/phenotype/MendelPackageState$Metadata;)V", 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        Map map = (Map) obj;
        ehhr ehhrVar = (ehhr) obj2;
        map.getClass();
        ehhrVar.getClass();
        return new ehjj(map, ehhrVar);
    }
}
