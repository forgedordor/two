package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import j$.time.Duration;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ssl {
    public final fcyh a;
    public final fcsu b;
    private final bxlc c;
    private final dlyb d;
    private final dqsn e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ssl(fcyh fcyhVar, bxlc bxlcVar, dlyb dlybVar, dqsn dqsnVar, @aoox fcsu fcsuVar) {
        fcyhVar.getClass();
        bxlcVar.getClass();
        dqsnVar.getClass();
        fcsuVar.getClass();
        this.a = fcyhVar;
        this.c = bxlcVar;
        this.d = dlybVar;
        this.e = dqsnVar;
        this.b = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Uri uri, final ssp sspVar, fcxy fcxyVar) throws Throwable {
        ssj ssjVar;
        ebsu ebsuVarA;
        ssl sslVar;
        Object obj;
        if (fcxyVar instanceof ssj) {
            ssjVar = (ssj) fcxyVar;
            int i = ssjVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ssjVar.d = i - Integer.MIN_VALUE;
            } else {
                ssjVar = new ssj(this, fcxyVar);
            }
        }
        Object objA = ssjVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ssjVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            Integer num = (Integer) aonl.i.e();
            if (num.intValue() <= 0) {
                ((eksl) ssm.a.h()).q("Audio level polling is disabled by override.");
                return cbcw.k();
            }
            ((eksl) ssm.a.h()).t("File AudioLevels extraction started for uri: %s", uri);
            dlyb dlybVar = this.d;
            if (!fdbq.f(uri.getScheme(), "content") && !fdbq.f(uri.getScheme(), "file")) {
                throw new UnsupportedOperationException("Does not support extracting external uri's.");
            }
            if (cqmz.s(uri)) {
                ebsuVarA = ebsu.a("com.android.providers.telephony");
            } else {
                ebsuVarA = ebsu.c;
                ebsuVarA.getClass();
            }
            num.getClass();
            Duration durationD = eoob.d(num.intValue());
            ssjVar.a = uri;
            ssjVar.e = this;
            ssjVar.f = sspVar;
            ssjVar.d = 1;
            objA = fdin.a(dlybVar.a.hE(), new dlya(dlybVar, uri, ebsuVarA, durationD, null), ssjVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            sslVar = this;
            obj = uri;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sspVar = ssjVar.f;
            sslVar = ssjVar.e;
            obj = ssjVar.a;
            fctl.b(objA);
        }
        if (objA == null) {
            throw new IllegalStateException("Required value was null.");
        }
        final dqcf dqcfVar = (dqcf) objA;
        eksp ekspVar = ssm.a;
        ((eksl) ekspVar.h()).t("Insert AudioLevels into database and notify at message id: %s", sspVar.c);
        sslVar.e.d("FileAudioLevelsHandler#updateAudioLevels", new Runnable() { // from class: sse
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                dqbw dqbwVarA;
                ssp sspVar2 = sspVar;
                final Uri uri2 = Uri.parse(sspVar2.d);
                String[] strArr = PartsTable.a;
                bsjl bsjlVar = new bsjl();
                bsjlVar.n(bary.b(sspVar2.c));
                bsjlVar.b(new Function() { // from class: ssf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        bsjl bsjlVar2 = (bsjl) obj2;
                        bsjlVar2.v(uri2);
                        return bsjlVar2;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }, new Function() { // from class: ssg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        bsjl bsjlVar2 = (bsjl) obj2;
                        bsjlVar2.q(uri2);
                        return bsjlVar2;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bsji bsjiVar = new bsji(bsjlVar);
                bsje bsjeVarC = PartsTable.c();
                bsjeVarC.A("FileAudioLevelsHandler#queryParts");
                bsjeVarC.f(new Function() { // from class: ssh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        return ((bsgr) obj2).V;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bsjeVarC.k(bsjiVar);
                bsjeVarC.h(new Function() { // from class: ssi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        bsjl bsjlVar2 = (bsjl) obj2;
                        int iIntValue = PartsTable.e().intValue();
                        if (iIntValue < 59470) {
                            dqru.x("voice_metadata", iIntValue);
                        }
                        bsjlVar2.ap(new dqpn("parts.voice_metadata", 6));
                        return bsjlVar2;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bsjeVarC.y(1);
                ekgb ekgbVarZ = bsjeVarC.b().z();
                ekgbVarZ.getClass();
                PartsTable.BindData bindData = (PartsTable.BindData) fcva.P(ekgbVarZ);
                bsjh bsjhVar = new bsjh();
                bsjhVar.ap("FileAudioLevelsHandler#updateStatus");
                bsjhVar.af(bsjiVar);
                dqcf dqcfVar2 = dqcfVar;
                if (bindData != null) {
                    dqbw dqbwVarA2 = bindData.A();
                    dqbwVarA2.getClass();
                    dqbv dqbvVar = (dqbv) dqbwVarA2.toBuilder();
                    dqbvVar.getClass();
                    dqbx.b(dqcfVar2, dqbvVar);
                    dqbwVarA = dqbx.a(dqbvVar);
                } else {
                    dqbv dqbvVar2 = (dqbv) dqbw.a.createBuilder();
                    dqbvVar2.getClass();
                    dqbx.b(dqcfVar2, dqbvVar2);
                    dqbwVarA = dqbx.a(dqbvVar2);
                }
                int iIntValue = PartsTable.e().intValue();
                int iIntValue2 = PartsTable.e().intValue();
                if (iIntValue2 < 59470) {
                    dqru.x("voice_metadata", iIntValue2);
                }
                if (iIntValue >= 59470) {
                    bsjhVar.a.put("voice_metadata", dqbwVarA.toByteArray());
                }
                bsjhVar.b().e();
            }
        });
        sslVar.c.l(barn.b(sspVar.b), bary.b(sspVar.c), new String[0]);
        ((eksl) ekspVar.h()).t("File AudioLevels PWQ event completed for uri: %s.", obj);
        return cbcw.i();
    }
}
