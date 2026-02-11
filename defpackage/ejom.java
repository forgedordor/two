package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejom implements ejop {
    private static final ekhx a = ekhx.s(eyzy.ADDRESS_ANNOTATION, eyzy.EMAIL_ANNOTATION, eyzy.PHONE_ANNOTATION);
    private final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejom(boolean z) {
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
    
        if (r5.c != false) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ejop
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList a(ezcy ezcyVar, Locale locale) {
        ezdx ezdxVar = ezcyVar.f;
        if (ezdxVar == null) {
            ezdxVar = ezdx.a;
        }
        if (ezdxVar.b.size() != 0) {
            if (!this.b) {
                if ((ezcyVar.c & 32) != 0) {
                    ezgm ezgmVar = ezcyVar.o;
                    if (ezgmVar == null) {
                        ezgmVar = ezgm.a;
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            ezdx ezdxVar2 = ezcyVar.f;
            ezdx ezdxVar3 = ezdxVar2 == null ? ezdx.a : ezdxVar2;
            if (ezdxVar2 == null) {
                ezdxVar2 = ezdx.a;
            }
            Iterator<E> it = ((ezdv) ezdxVar3.b.get(ezdxVar2.b.size() - 1)).f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ezds ezdsVar = (ezds) it.next();
                ekhx ekhxVar = a;
                eyzy eyzyVarB = eyzy.b(ezdsVar.e);
                if (eyzyVarB == null) {
                    eyzyVarB = eyzy.UNRECOGNIZED;
                }
                if (ekhxVar.contains(eyzyVarB)) {
                    ezgh ezghVar = (ezgh) ezgi.a.createBuilder();
                    ezgq ezgqVar = ezgq.a;
                    ezghVar.copyOnWrite();
                    ezgi ezgiVar = (ezgi) ezghVar.instance;
                    ezgqVar.getClass();
                    ezgiVar.d = ezgqVar;
                    ezgiVar.c = 26;
                    ezgf ezgfVar = (ezgf) ezgg.b.createBuilder();
                    ezgfVar.copyOnWrite();
                    ((ezgg) ezgfVar.instance).f = 1.0f;
                    ezal ezalVar = ezal.STARRING_PROVIDER;
                    ezgfVar.copyOnWrite();
                    ((ezgg) ezgfVar.instance).g = ezalVar.a();
                    ezan ezanVar = ezan.STARRING;
                    ezgfVar.copyOnWrite();
                    ((ezgg) ezgfVar.instance).l = ezanVar.a();
                    ezghVar.copyOnWrite();
                    ezgi ezgiVar2 = (ezgi) ezghVar.instance;
                    ezgg ezggVar = (ezgg) ezgfVar.build();
                    ezggVar.getClass();
                    ezgiVar2.e = ezggVar;
                    ezgiVar2.b |= 1;
                    arrayList.add((ezgi) ezghVar.build());
                    break;
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    @Override // defpackage.ejop
    public final /* synthetic */ void b() {
    }
}
