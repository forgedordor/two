package defpackage;

import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.IntStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejow implements ejoz {
    public final ekhx a;
    private final euof b;
    private final ejjh c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejow(ejjh ejjhVar, euof euofVar) {
        this.c = ejjhVar;
        this.b = euofVar;
        this.a = ekhx.o(new evsz(ejjhVar.m, ejjh.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v9, resolved type: V */
    /* JADX DEBUG: Multi-variable search result rejected for r11v4, resolved type: V */
    /* JADX DEBUG: Multi-variable search result rejected for r11v8, resolved type: V */
    /* JADX DEBUG: Multi-variable search result rejected for r2v9, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r9v6, resolved type: E */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ca  */
    @Override // defpackage.ejoz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List a(ezcy ezcyVar, final List list) {
        char c;
        int i;
        int i2;
        ekgp ekgpVar = (ekgp) IntStream.CC.range(0, list.size()).boxed().collect(ekcv.a(new Function() { // from class: ejou
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ejoy.a((ezgi) list.get(((Integer) obj).intValue()));
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, Function$CC.identity()));
        int i3 = ekgb.d;
        ekgb ekgbVar = ekoe.a;
        ekhx ekhxVar = this.a;
        if (!ekhxVar.isEmpty()) {
            ekgbVar = (ekgb) Collection.EL.stream(list).filter(new Predicate() { // from class: ejov
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Predicate
                /* renamed from: negate */
                public final /* synthetic */ Predicate mo538negate() {
                    return Predicate$CC.$default$negate(this);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    ezgg ezggVar = ((ezgi) obj).e;
                    if (ezggVar == null) {
                        ezggVar = ezgg.b;
                    }
                    ezan ezanVarB = ezan.b(ezggVar.l);
                    if (ezanVarB == null) {
                        ezanVarB = ezan.UNRECOGNIZED;
                    }
                    return this.a.a.contains(ezanVarB);
                }
            }).collect(ekcv.a);
            list.removeAll(ekgbVar);
        }
        ekfw ekfwVar = new ekfw();
        ezdx ezdxVar = ezcyVar.f;
        if (ezdxVar == null) {
            ezdxVar = ezdx.a;
        }
        List listA = ejmv.a(ezdxVar);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ekfwVar.h(new euoi((ezgi) it.next()));
        }
        euoj euojVar = new euoj(ekfwVar.g(), listA);
        euof euofVar = this.b;
        ejjh ejjhVar = this.c;
        boolean z = ejjhVar.i;
        int iA = ejje.a(ejjhVar.f);
        if (iA == 0) {
            iA = 1;
        }
        String str = iA != 1 ? iA != 2 ? iA != 3 ? "FILTER_TOP_IMPRESSION" : "FILTER_EACH_BY_RERANKER_SCORE" : "FILTER_ALL_BY_TOP_RERANKER_SCORE" : "NO_FILTERING";
        switch (str.hashCode()) {
            case -401835270:
                if (!str.equals("FILTER_TOP_IMPRESSION")) {
                    c = 65535;
                    break;
                } else {
                    c = 3;
                    break;
                }
            case -313826004:
                if (str.equals("FILTER_ALL_BY_TOP_RERANKER_SCORE")) {
                    c = 1;
                    break;
                }
                break;
            case 1157076240:
                if (str.equals("FILTER_EACH_BY_RERANKER_SCORE")) {
                    c = 2;
                    break;
                }
                break;
            case 1669599308:
                if (str.equals("NO_FILTERING")) {
                    c = 0;
                    break;
                }
                break;
        }
        if (c == 0) {
            i = 1;
        } else if (c == 1) {
            i = 2;
        } else if (c == 2) {
            i = 3;
        } else {
            if (c != 3) {
                throw new IllegalArgumentException();
            }
            i = 4;
        }
        float f = ejjhVar.g;
        int i4 = ejjhVar.j;
        if (i4 == 0) {
            i4 = ejjhVar.e;
        }
        euom euomVarA = euofVar.a(euojVar, z, i, f, i4);
        ArrayList arrayList = new ArrayList();
        int iA2 = ejje.a(ejjhVar.f);
        if (iA2 != 0 && iA2 == 4) {
            List list2 = euomVarA.b;
            if (list2.isEmpty()) {
                i2 = 0;
            } else {
                i2 = 0;
                Iterator it2 = ((euok) list2.get(0)).a.a.iterator();
                while (it2.hasNext()) {
                    arrayList.add(ejoy.d(((euoi) it2.next()).a, Optional.of(Double.valueOf(((euok) list2.get(0)).b)), 6));
                }
            }
        } else {
            i2 = 0;
            Iterator it3 = euomVarA.a.iterator();
            while (it3.hasNext()) {
                arrayList.add(ejoy.d(((euol) it3.next()).a.a, Optional.of(Double.valueOf(r9.b)), 4));
            }
        }
        if (!ekhxVar.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            int i5 = i2;
            while (i2 < arrayList.size() && i5 < ekgbVar.size()) {
                ezgi ezgiVar = (ezgi) arrayList.get(i2);
                ezgi ezgiVar2 = (ezgi) ekgbVar.get(i5);
                int size = arrayList2.size();
                if (ejjhVar.i) {
                    if (((Integer) ekgpVar.get(ejoy.a(ezgiVar2))).intValue() == size) {
                        arrayList2.add(ezgiVar2);
                        i5++;
                    } else {
                        arrayList2.add(ezgiVar);
                        i2++;
                    }
                } else if (((Integer) ekgpVar.get(ejoy.a(ezgiVar))).intValue() > ((Integer) ekgpVar.get(ejoy.a(ezgiVar2))).intValue()) {
                    arrayList2.add(ezgiVar2);
                    i5++;
                } else {
                    arrayList2.add(ezgiVar);
                    i2++;
                }
            }
            while (i5 < ekgbVar.size()) {
                arrayList2.add((ezgi) ekgbVar.get(i5));
                i5++;
            }
            while (i2 < arrayList.size()) {
                arrayList2.add((ezgi) arrayList.get(i2));
                i2++;
            }
            arrayList = arrayList2;
        }
        if (ejjhVar.h) {
            ejoy.c(arrayList);
        }
        return arrayList;
    }
}
