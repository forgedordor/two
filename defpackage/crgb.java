package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crgb extends fcyz implements fdat {
    int a;
    final /* synthetic */ crgd b;
    final /* synthetic */ List c;
    final /* synthetic */ MessageCoreData d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public crgb(fcxy fcxyVar, crgd crgdVar, List list, MessageCoreData messageCoreData) {
        super(2, fcxyVar);
        this.b = crgdVar;
        this.c = list;
        this.d = messageCoreData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((crgb) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054 A[Catch: Exception -> 0x0016, TryCatch #2 {Exception -> 0x0016, blocks: (B:6:0x000e, B:18:0x0050, B:20:0x0054, B:36:0x00ac, B:7:0x0012, B:15:0x0038, B:12:0x0021), top: B:48:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c0  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ezcy ezcyVar;
        ejkp ejkpVar;
        Throwable th;
        boolean zIsEmpty;
        boolean z;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        boolean z2 = false;
        try {
        } catch (Exception e) {
            cqbd cqbdVarE = this.b.n.e();
            cqbdVarE.I("Problem calling SensitiveClassifier models.");
            cqbdVarE.s(e);
        }
        if (i == 0) {
            fctl.b(obj);
            crgd crgdVar = this.b;
            List list = this.c;
            MessageCoreData messageCoreData = this.d;
            int i2 = ekgb.d;
            ekfw ekfwVar = new ekfw();
            this.a = 1;
            obj = crgdVar.d(list, messageCoreData, ekfwVar, this);
            if (obj == fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            ezcyVar = (ezcy) this.e;
            fctl.b(obj);
            ejkpVar = (ejkp) obj;
            if (ejkpVar != null) {
                cqbd cqbdVarE2 = this.b.n.e();
                cqbdVarE2.I("SmartReplyLib is null.");
                cqbdVarE2.r();
            } else {
                try {
                    zIsEmpty = ejkpVar.f.a(ezcyVar).isEmpty();
                    try {
                        ezdx ezdxVar = ezcyVar.f;
                        if (ezdxVar == null) {
                            ezdxVar = ezdx.a;
                        }
                        List list2 = (List) Collection.EL.stream(ezdxVar.b).map(new Function() { // from class: ejkm
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                ezdv ezdvVar = (ezdv) obj2;
                                return ezdvVar.b == 30 ? (String) ezdvVar.c : "";
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }).collect(Collectors.toCollection(new Supplier() { // from class: ejkn
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                return new ArrayList();
                            }
                        }));
                        ejkh ejkhVar = ejkpVar.c.e;
                        if (ejkhVar == null) {
                            ejkhVar = ejkh.a;
                        }
                        z = (!ejkr.c(list2, ejkhVar)) & zIsEmpty;
                    } catch (Throwable th2) {
                        th = th2;
                        ((ekrd) ((ekrd) ((ekrd) ejkp.a.i()).g(th)).h("com/google/chat/smartmessaging/smartreply/android/SmartReplyLib", "isSafeToSuggest", (char) 232, "SmartReplyLib.java")).q("failure in sensitive classifier");
                        z = zIsEmpty;
                        if (z) {
                        }
                        return Boolean.valueOf(z2);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    zIsEmpty = false;
                }
                if (z) {
                    z2 = true;
                }
            }
            return Boolean.valueOf(z2);
        }
        fctl.b(obj);
        ezcy ezcyVar2 = (ezcy) obj;
        crgd crgdVar2 = this.b;
        int i3 = ekgb.d;
        ekfw ekfwVar2 = new ekfw();
        this.e = ezcyVar2;
        this.a = 2;
        Object objG = crgdVar2.g(ekfwVar2, this);
        if (objG != fcylVar) {
            ezcyVar = ezcyVar2;
            obj = objG;
            ejkpVar = (ejkp) obj;
            if (ejkpVar != null) {
            }
            return Boolean.valueOf(z2);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        crgb crgbVar = new crgb(fcxyVar, this.b, this.c, this.d);
        crgbVar.e = obj;
        return crgbVar;
    }
}
