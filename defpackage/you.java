package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import j$.time.Duration;
import j$.util.Map;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class you implements aalp {
    public final yow a;
    public final afzc b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fdjx g;
    public final aqzm h;
    public final Map i;
    public final ajmh j;
    private final fcsu k;
    private final fcsu l;
    private final cult m;
    private final Conversation n;
    private final aqkb o;
    private final aafq p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public you(yow yowVar, afzc afzcVar, fcsu fcsuVar, fcsu fcsuVar2, aafq aafqVar, fcsu fcsuVar3, @aoox fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fdjx fdjxVar, cult cultVar, Conversation conversation, aqkb aqkbVar, aqzm aqzmVar) {
        yowVar.getClass();
        afzcVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar6.getClass();
        fdjxVar.getClass();
        cultVar.getClass();
        conversation.getClass();
        aqzmVar.getClass();
        this.a = yowVar;
        this.b = afzcVar;
        this.k = fcsuVar;
        this.c = fcsuVar2;
        this.p = aafqVar;
        this.d = fcsuVar3;
        this.l = fcsuVar4;
        this.e = fcsuVar5;
        this.f = fcsuVar6;
        this.g = fdjxVar;
        this.m = cultVar;
        this.n = conversation;
        this.o = aqkbVar;
        this.h = aqzmVar;
        this.i = new LinkedHashMap();
        this.j = conversation.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:91:0x0218 */
    /* JADX DEBUG: Type inference failed for r2v18. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x013d, code lost:
    
        if (((java.lang.Boolean) ((defpackage.cczi) defpackage.stt.j.get()).e()).booleanValue() != false) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0223  */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [dlro] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r16v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.util.Collection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final auyl a(fdjx fdjxVar, final yon yonVar) {
        amsy amsyVar;
        String str;
        boolean z;
        yqc yqcVar;
        yqc yqcVar2;
        final List listA;
        yot yotVar;
        dlps dlpqVar;
        String str2;
        ?? B;
        yqc yqcVar3;
        ?? arrayList;
        evsx evsxVar;
        amsy amsyVar2 = yonVar.a;
        final Uri uriE = amsyVar2.e();
        boolean z2 = yonVar.h;
        int i = z2 ? 4 : 3;
        yow yowVar = this.a;
        Duration durationH = amsyVar2.h();
        durationH.getClass();
        final yov yovVarA = yowVar.a(uriE, durationH, i);
        amyb amybVarFm = amsyVar2.fm();
        boolean z3 = amybVarFm != null ? ((amxm) amybVarFm).b : false;
        boolean z4 = yonVar.d;
        if (!z2 && z3) {
            this.j.L(yonVar.e, 4);
        }
        String str3 = yonVar.c;
        boolean z5 = yonVar.b;
        if (z2 || !z3) {
            ajlt ajltVar = yonVar.e;
            ynj ynjVar = yonVar.f;
            amji amjiVarA = amsyVar2.a();
            fcsu fcsuVar = this.k;
            MessageId messageIdB = ajltVar.b();
            if (((Optional) fcsuVar.b()).isPresent()) {
                String str4 = ynjVar != null ? ynjVar.b : null;
                if (str4 == null || str4.length() == 0 || amjiVarA == null || (str2 = amjiVarA.a) == null) {
                    amsyVar = amsyVar2;
                    listA = fcvo.a;
                } else {
                    aafq aafqVar = this.p;
                    ynjVar.getClass();
                    amsyVar = amsyVar2;
                    listA = aafqVar.a(ynjVar.b, str2, ynjVar.a);
                }
                boolean zIsEmpty = listA.isEmpty();
                Map map = this.i;
                Boolean bool = (Boolean) Map.EL.getOrDefault(map, uriE, false);
                boolean zBooleanValue = bool.booleanValue();
                map.put(uriE, bool);
                boolean z6 = true;
                if (!zBooleanValue && zIsEmpty) {
                    z6 = false;
                }
                final sxq sxqVar = new sxq(z6);
                yot yotVar2 = new yot(this, uriE, sxqVar, messageIdB);
                sxx sxxVar = new sxx(new sxu(((sya) ((Optional) fcsuVar.b()).get()).a.a.a, uriE));
                fduf fdufVar = sxqVar.a;
                boolean zBooleanValue2 = ((Boolean) fdufVar.c()).booleanValue();
                if (((Boolean) ((cczi) stu.a.get()).e()).booleanValue()) {
                    if (amjiVarA == null) {
                        if (((Boolean) ((cczi) stu.b.get()).e()).booleanValue()) {
                            cczi ccziVar = stt.a;
                        }
                        str = str3;
                        yotVar = yotVar2;
                    } else {
                        str = str3;
                        int i2 = amjiVarA.b - 1;
                        yotVar = yotVar2;
                        if (i2 == 2) {
                            z = z5;
                            yqcVar = null;
                            dlpqVar = new dlpq(null);
                        } else if (i2 == 3) {
                            yqcVar = null;
                            String str5 = amjiVarA.a;
                            if (str5 != null) {
                                z = z5;
                                dlpqVar = new dlpp(str5, zBooleanValue2, listA, new dlow(null));
                            } else {
                                z = z5;
                                dlpqVar = null;
                            }
                        } else if (i2 != 5) {
                            z = z5;
                            yqcVar = null;
                            dlpqVar = null;
                        }
                        if (dlpqVar != null) {
                            yqcVar2 = new yqc(dlpqVar, yotVar, fdufVar, sxxVar, new fdae() { // from class: yoq
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    sxq sxqVar2 = sxqVar;
                                    boolean z7 = true;
                                    if (!((Boolean) sxqVar2.a.c()).booleanValue() && listA.isEmpty()) {
                                        z7 = false;
                                    }
                                    sxqVar2.a(z7);
                                    return fctx.a;
                                }
                            });
                        }
                    }
                    yqcVar = null;
                    dlpqVar = new dlpr(null);
                    z = z5;
                    if (dlpqVar != null) {
                    }
                } else {
                    str = str3;
                    yotVar = yotVar2;
                    z = z5;
                    yqcVar = null;
                    dlpqVar = null;
                    if (dlpqVar != null) {
                    }
                }
            } else {
                amsyVar = amsyVar2;
                str = str3;
                z = z5;
                yqcVar = null;
            }
            yqcVar2 = yqcVar;
        } else {
            amsyVar = amsyVar2;
            str = str3;
            z = z5;
            yqcVar = null;
            yqcVar2 = null;
        }
        ypm ypmVar = new ypm(z4, this.o.a());
        boolean z7 = yonVar.g;
        if (((Boolean) aonl.g.e()).booleanValue()) {
            dqcs dqcsVar = amsyVar.g().c;
            if (dqcsVar == null) {
                dqcsVar = dqcs.a;
            }
            dqcsVar.getClass();
            B = dqct.b(dqcsVar, false);
        } else {
            B = yqcVar;
        }
        dqbw dqbwVarG = amsyVar.g();
        if (((Boolean) this.l.b()).booleanValue()) {
            dqcf dqcfVarA = dqby.a(dqbwVarG);
            if (dqcfVarA == null || (evsxVar = dqcfVarA.b) == null) {
                arrayList = yqcVar;
            } else {
                arrayList = new ArrayList(fcva.p(evsxVar, 10));
                Iterator it = evsxVar.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    diph.a(iIntValue);
                    arrayList.add(new diph(iIntValue));
                }
            }
            if (arrayList != 0 && !arrayList.isEmpty()) {
                yqcVar3 = arrayList;
            }
        } else {
            yqcVar3 = yqcVar;
        }
        final ypn ypnVar = new ypn(yovVarA, new fdae() { // from class: yoo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                yovVarA.j();
                ekrg ekrgVar = yow.a;
                ekrd ekrdVar = (ekrd) ekrgVar.e().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/audio/AudioPlayerProvider", "removeCachedAudioPlayer", 96, "AudioPlayerProvider.kt");
                Uri uri = uriE;
                ekrdVar.t("Remove cached AudioPlayer with uri: %s", uri);
                if (((yov) this.a.b.remove(uri)) == null) {
                    ((ekrd) ekrgVar.j().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/audio/AudioPlayerProvider", "removeCachedAudioPlayer", 99, "AudioPlayerProvider.kt")).q("Tried to remove AudioPlayer from cache when it does not exist.");
                }
                return fctx.a;
            }
        }, str, z, z2, z3, new fdae() { // from class: ypk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return false;
            }
        }, new fdae() { // from class: yop
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                yon yonVar2 = yonVar;
                if (!yonVar2.h) {
                    you youVar = this;
                    ajlt ajltVar2 = yonVar2.e;
                    ajmh ajmhVar = youVar.j;
                    ajmhVar.L(ajltVar2, 2);
                    if (youVar.h.a() && yonVar2.g) {
                        ajmhVar.L(ajltVar2, 6);
                    }
                }
                return fctx.a;
            }
        }, yqcVar2, z7, B, yqcVar3, yonVar.i, ypmVar);
        return auyp.a(auyf.c(this.m.a, fdjxVar, new fdap() { // from class: yor
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dlro dlroVar;
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                ypn ypnVar2 = ypnVar;
                dlro dlroVar2 = ypnVar2.j;
                if (dlroVar2 != null) {
                    dlroVar = new dlro(dlroVar2.a, dlroVar2.b, dlroVar2.c, dlroVar2.d, dlroVar2.e, dlroVar2.f, dlroVar2.g, zBooleanValue3);
                } else {
                    dlroVar = null;
                }
                return ypn.e(ypnVar2, dlroVar, 15359);
            }
        }));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aalp, java.lang.AutoCloseable
    public final void close() {
        this.i.clear();
    }
}
