package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import j$.time.Duration;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnoy {
    public static final /* synthetic */ int c = 0;
    private final fcsu f;
    private final cogw g;
    private final cnpi h;
    private final cmrp i;
    private final fcsu j;
    private final fcsu k;
    private static final cqce d = cqce.g("Bugle", "TelephonyWipeoutDetector");
    static final cczi a = cdag.h(cdag.b, "enable_message_count_for_wipeout", true);
    static final cczi b = cdag.q(172575264, "check_for_permissions");
    private static final Object e = new Object();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnoy(fcsu fcsuVar, cogw cogwVar, cnpi cnpiVar, cmrp cmrpVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        this.f = fcsuVar;
        this.g = cogwVar;
        this.h = cnpiVar;
        this.i = cmrpVar;
        this.j = fcsuVar2;
        this.k = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Optional a(emjt emjtVar) {
        Optional optionalB = b(emjtVar);
        return optionalB.isEmpty() ? Optional.empty() : ((cnoz) optionalB.get()).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't wrap try/catch for region: R(3:(4:100|31|(4:33|(2:35|36)(8:37|38|91|39|(3:41|42|(1:44)(1:45))(1:46)|47|56|(1:58)(1:59))|60|(3:102|62|112)(1:111))(2:67|110)|68)|96|29) */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0387, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0388, code lost:
    
        r25 = r4;
     */
    /* JADX WARN: Type inference failed for: r0v38, types: [cczi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v44, types: [cczi, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Optional b(emjt emjtVar) {
        Optional optionalOf;
        int i;
        int iH;
        long j;
        Optional optional;
        Optional optional2;
        int i2;
        Optional optional3;
        int i3;
        fcsu fcsuVar;
        boolean z;
        Iterator it;
        cqbd cqbdVarE;
        int i4;
        Optional optionalEmpty;
        emjt emjtVar2 = emjtVar;
        boolean z2 = true;
        ejwl.l(!ecem.g());
        synchronized (e) {
            long jA = this.g.a();
            Optional optionalEmpty2 = Optional.empty();
            fcsu fcsuVar2 = this.h.a;
            ArrayList arrayList = new ArrayList();
            Optional optionalEmpty3 = Optional.empty();
            Optional optionalEmpty4 = Optional.empty();
            if (((Boolean) a.e()).booleanValue()) {
                brdr brdrVarD = MessagesTable.d();
                brdrVarD.A("executeAllHeuristicsDetailed1");
                brdrVarD.s();
                brdrVarD.h(new Function() { // from class: cnow
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        brec brecVar = (brec) obj;
                        int i5 = cnoy.c;
                        brecVar.ac();
                        return brecVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                int iH2 = brdrVarD.b().h();
                brdr brdrVarD2 = MessagesTable.d();
                brdrVarD2.A("executeAllHeuristicsDetailed2");
                brdrVarD2.s();
                brdrVarD2.h(new Function() { // from class: cnox
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        brec brecVar = (brec) obj;
                        int i5 = cnoy.c;
                        brecVar.ad();
                        return brecVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                iH = brdrVarD2.b().h();
                optionalOf = optionalEmpty2;
                i = iH2;
            } else {
                optionalOf = optionalEmpty2;
                i = 0;
                iH = 0;
            }
            if (((Boolean) b.e()).booleanValue() && !((cnmc) this.k.b()).a()) {
                Duration durationOfMillis = Duration.ofMillis(this.g.a() - jA);
                emjp emjpVar = (emjp) emju.a.createBuilder();
                evrj evrjVarA = evwz.a(durationOfMillis);
                emjpVar.copyOnWrite();
                emju emjuVar = (emju) emjpVar.instance;
                evrjVarA.getClass();
                emjuVar.g = evrjVarA;
                emjuVar.b |= 8;
                int iB = cnma.b(Optional.of(Integer.valueOf(i)));
                emjpVar.copyOnWrite();
                emju emjuVar2 = (emju) emjpVar.instance;
                emjuVar2.j = iB - 1;
                emjuVar2.b |= 64;
                int iB2 = cnma.b(Optional.of(Integer.valueOf(iH)));
                emjpVar.copyOnWrite();
                emju emjuVar3 = (emju) emjpVar.instance;
                emjuVar3.k = iB2 - 1;
                emjuVar3.b |= 128;
                emjpVar.copyOnWrite();
                emju emjuVar4 = (emju) emjpVar.instance;
                emjuVar4.c = emjtVar2.g;
                emjuVar4.b |= 1;
                emjpVar.copyOnWrite();
                emju emjuVar5 = (emju) emjpVar.instance;
                emjuVar5.h = 3;
                emjuVar5.b |= 16;
                emjpVar.copyOnWrite();
                emju emjuVar6 = (emju) emjpVar.instance;
                emjuVar6.i = 1;
                emjuVar6.b |= 32;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    emjpVar.a((emjv) it2.next());
                }
                ellg ellgVar = (ellg) ellh.a.createBuilder();
                ellf ellfVar = ellf.TELEPHONY_WIPEOUT_DETECTOR_EXECUTION_EVENT;
                ellgVar.copyOnWrite();
                ellh ellhVar = (ellh) ellgVar.instance;
                ellhVar.j = ellfVar.f11do;
                ellhVar.b |= 1;
                ellgVar.copyOnWrite();
                ellh ellhVar2 = (ellh) ellgVar.instance;
                emju emjuVar7 = (emju) emjpVar.build();
                emjuVar7.getClass();
                ellhVar2.aq = emjuVar7;
                ellhVar2.d |= 16384;
                ((aill) fcsuVar2.b()).j(ellgVar);
                return Optional.empty();
            }
            try {
                optionalEmpty3 = Optional.of(Integer.valueOf(this.i.ao()));
            } catch (Throwable th) {
                d.e().s(th);
                ((ains) this.j.b()).c("Bugle.Wipeout.ErrorWhenGettingTelephonyCount.Sms");
            }
            try {
                optionalEmpty4 = Optional.of(Integer.valueOf(this.i.an()));
            } catch (Throwable th2) {
                d.e().s(th2);
                ((ains) this.j.b()).c("Bugle.Wipeout.ErrorWhenGettingTelephonyCount.Mms");
            }
            try {
                boolean zBooleanValue = false;
                for (Iterator it3 = ((Set) this.f.b()).iterator(); it3.hasNext(); it3 = it) {
                    try {
                        cnpg cnpgVar = (cnpg) it3.next();
                        if (cnpgVar.g.contains(emjtVar2)) {
                            if (((Boolean) cnpgVar.e.b().e()).booleanValue()) {
                                long jA2 = cnpgVar.h.a();
                                Optional optionalEmpty5 = Optional.empty();
                                boolean zBooleanValue2 = ((Boolean) cnpgVar.f.b().e()).booleanValue();
                                try {
                                    optionalEmpty5 = cnpgVar.c.a();
                                    i4 = optionalEmpty5.isPresent() ? true != ((Boolean) optionalEmpty5.get()).booleanValue() ? 3 : 2 : 5;
                                    j = jA;
                                    i3 = i;
                                    fcsuVar = fcsuVar2;
                                    it = it3;
                                } catch (Throwable th3) {
                                    j = jA;
                                    try {
                                        cqbdVarE = cnpg.a.e();
                                        cqbdVarE.I("Error while executing wipeout heuristic");
                                        i3 = i;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        optional = optionalEmpty3;
                                        optional2 = optionalEmpty4;
                                        i2 = iH;
                                        optional3 = optionalOf;
                                        cnph.a(emjtVar, Duration.ofMillis(this.g.a() - j), optional, optional2, i, i2, optional3, fcsuVar2, arrayList);
                                        throw th;
                                    }
                                    try {
                                        emjx emjxVar = cnpgVar.d;
                                        cqbdVarE.A("heuristicName", emjxVar);
                                        cqbdVarE.s(th3);
                                        fcsuVar = fcsuVar2;
                                        it = it3;
                                        ((eksl) ((eksl) ((eksl) cnpg.b.i()).g(th3)).h("com/google/android/apps/messaging/shared/telephony/WipeoutDetectionHeuristicExecutor", "detectWipeout", 121, "WipeoutDetectionHeuristicExecutor.java")).w("Error while executing wipeout heuristic %d, error=%s", emjxVar.e, new esvh(esvg.NO_USER_DATA, th3.getMessage()));
                                        i4 = 4;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        optional = optionalEmpty3;
                                        optional2 = optionalEmpty4;
                                        i2 = iH;
                                        optional3 = optionalOf;
                                        i = i3;
                                        cnph.a(emjtVar, Duration.ofMillis(this.g.a() - j), optional, optional2, i, i2, optional3, fcsuVar2, arrayList);
                                        throw th;
                                    }
                                }
                                Duration durationOfMillis2 = Duration.ofMillis(cnpgVar.h.a() - jA2);
                                emjx emjxVar2 = cnpgVar.d;
                                emjv emjvVar = (emjv) emjz.a.createBuilder();
                                emjvVar.copyOnWrite();
                                emjz emjzVar = (emjz) emjvVar.instance;
                                emjzVar.c = emjxVar2.e;
                                z = true;
                                emjzVar.b |= 1;
                                emjvVar.copyOnWrite();
                                emjz emjzVar2 = (emjz) emjvVar.instance;
                                emjzVar2.d = i4 - 1;
                                emjzVar2.b |= 2;
                                evrj evrjVarA2 = evwz.a(durationOfMillis2);
                                emjvVar.copyOnWrite();
                                emjz emjzVar3 = (emjz) emjvVar.instance;
                                evrjVarA2.getClass();
                                emjzVar3.e = evrjVarA2;
                                emjzVar3.b |= 4;
                                emjvVar.copyOnWrite();
                                emjz emjzVar4 = (emjz) emjvVar.instance;
                                emjzVar4.b |= 8;
                                emjzVar4.f = zBooleanValue2;
                                arrayList.add(emjvVar);
                                optionalEmpty = zBooleanValue2 ? Optional.empty() : optionalEmpty5;
                            } else {
                                optionalEmpty = Optional.empty();
                                j = jA;
                                i3 = i;
                                fcsuVar = fcsuVar2;
                                it = it3;
                                z = true;
                            }
                            if (!optionalEmpty.isEmpty()) {
                                try {
                                    zBooleanValue |= ((Boolean) optionalEmpty.get()).booleanValue();
                                    optionalOf = Optional.of(Boolean.valueOf(zBooleanValue));
                                } catch (Throwable th6) {
                                    th = th6;
                                    optional = optionalEmpty3;
                                    optional2 = optionalEmpty4;
                                    i2 = iH;
                                    optional3 = optionalOf;
                                    i = i3;
                                    fcsuVar2 = fcsuVar;
                                    cnph.a(emjtVar, Duration.ofMillis(this.g.a() - j), optional, optional2, i, i2, optional3, fcsuVar2, arrayList);
                                    throw th;
                                }
                            }
                        } else {
                            z = z2;
                            j = jA;
                            i3 = i;
                            fcsuVar = fcsuVar2;
                            it = it3;
                        }
                        emjtVar2 = emjtVar;
                        z2 = z;
                        i = i3;
                        jA = j;
                        fcsuVar2 = fcsuVar;
                    } catch (Throwable th7) {
                        th = th7;
                        j = jA;
                        optional = optionalEmpty3;
                        optional2 = optionalEmpty4;
                        i2 = iH;
                        optional3 = optionalOf;
                        cnph.a(emjtVar, Duration.ofMillis(this.g.a() - j), optional, optional2, i, i2, optional3, fcsuVar2, arrayList);
                        throw th;
                    }
                }
                j = jA;
                i3 = i;
                fcsuVar = fcsuVar2;
                Optional optionalOf2 = Optional.of(new cnoz(optionalOf, optionalEmpty3, optionalEmpty4));
                cnph.a(emjtVar, Duration.ofMillis(this.g.a() - j), optionalEmpty3, optionalEmpty4, i3, iH, optionalOf, fcsuVar, arrayList);
                return optionalOf2;
            } catch (Throwable th8) {
                th = th8;
                j = jA;
            }
        }
    }
}
