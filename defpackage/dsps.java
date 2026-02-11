package defpackage;

import android.os.Parcelable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dsps implements dsor {
    private static final eksp g = eksp.c("GnpSdk");
    public final dsoj a;
    public final fdjx b;
    public final dsoq c;
    public final Map d;
    public final Map e;
    public final Set f;
    private final dsah h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dsps(dsoj dsojVar, fdjx fdjxVar, dsoq dsoqVar, dsah dsahVar) {
        dsojVar.getClass();
        fdjxVar.getClass();
        dsoqVar.getClass();
        dsahVar.getClass();
        this.a = dsojVar;
        this.b = fdjxVar;
        this.c = dsoqVar;
        this.h = dsahVar;
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
        this.f = new LinkedHashSet();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final dxft b(dsbi dsbiVar, List list) {
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                etnt etntVar = (etnt) it.next();
                etns etnsVarB = etns.b(etntVar.c);
                if (etnsVarB == null) {
                    etnsVarB = etns.UNSPECIFIED;
                }
                if (etnsVarB == etns.LIGHT) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        etnt etntVar2 = (etnt) it2.next();
                        etns etnsVarB2 = etns.b(etntVar2.c);
                        if (etnsVarB2 == null) {
                            etnsVarB2 = etns.UNSPECIFIED;
                        }
                        if (etnsVarB2 == etns.DARK) {
                            return new dxfx(new fcti(etntVar, etntVar2));
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        } catch (NoSuchElementException unused) {
            c(dsbiVar, dsoo.FAILED_THEME_NOT_FOUND);
            return new dxfp(new dsph());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void c(dsbi dsbiVar, dsoo dsooVar) {
        fdil.d(this.b, null, null, new dspr(this, dsbiVar, dsooVar, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019e  */
    @Override // defpackage.dsor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Parcelable parcelable, fcxy fcxyVar) {
        String strValueOf;
        dxft dxfxVar;
        dsos dsosVar;
        boolean z;
        etof etofVarB;
        int iOrdinal;
        String str;
        int i;
        final dsbi dsbiVar = (dsbi) parcelable;
        etnj etnjVar = dsbiVar.c().f;
        if (etnjVar == null) {
            etnjVar = etnj.a;
        }
        etni etniVarB = etni.b(etnjVar.e);
        if (etniVarB == null) {
            etniVarB = etni.UITYPE_NONE;
        }
        if (etniVarB.ordinal() != 16) {
            c(dsbiVar, dsoo.FAILED_UNSUPPORTED_UI);
            dxfxVar = new dxfp(new IllegalArgumentException("Unsupported UI type"), 13);
        } else {
            etnj etnjVar2 = dsbiVar.c().f;
            if (etnjVar2 == null) {
                etnjVar2 = etnj.a;
            }
            final etoh etohVar = etnjVar2.c == 5 ? (etoh) etnjVar2.d : etoh.a;
            etohVar.getClass();
            int i2 = etohVar.c;
            int iA = etog.a(i2);
            if (iA == 0) {
                throw null;
            }
            int i3 = iA - 1;
            if (i3 == 0) {
                strValueOf = i2 == 1 ? (String) etohVar.d : "";
            } else if (i3 == 1) {
                c(dsbiVar, dsoo.FAILED_UNSUPPORTED_UI);
                dxfxVar = new dxfp(new IllegalArgumentException("Element tag isn't supported for Jetpack Compose tooltip."), 15);
            } else if (i3 == 2) {
                strValueOf = String.valueOf(i2 == 9 ? ((Integer) etohVar.d).intValue() : 0);
            } else {
                if (i3 != 3) {
                    throw new fctg();
                }
                c(dsbiVar, dsoo.FAILED_UNSUPPORTED_UI);
                dxfxVar = new dxfp(new IllegalArgumentException("Tooltip target not set."), 14);
            }
            final String str2 = strValueOf;
            str2.getClass();
            evtg evtgVar = etohVar.i;
            evtgVar.getClass();
            dxft dxftVarB = b(dsbiVar, evtgVar);
            if (dxftVarB instanceof dxfx) {
                fcti fctiVar = (fcti) ((dxfx) dxftVarB).a;
                etnt etntVar = (etnt) fctiVar.a;
                etnt etntVar2 = (etnt) fctiVar.b;
                if ((16 & etohVar.b) != 0) {
                    etlk etlkVar = etohVar.j;
                    if (etlkVar == null) {
                        etlkVar = etlk.a;
                    }
                    evtg evtgVar2 = etlkVar.i;
                    evtgVar2.getClass();
                    dxft dxftVarB2 = b(dsbiVar, evtgVar2);
                    if (dxftVarB2 instanceof dxfx) {
                        fcti fctiVar2 = (fcti) ((dxfx) dxftVarB2).a;
                        etnt etntVar3 = (etnt) fctiVar2.a;
                        etnt etntVar4 = (etnt) fctiVar2.b;
                        etlk etlkVar2 = etohVar.j;
                        if (etlkVar2 == null) {
                            etlkVar2 = etlk.a;
                        }
                        String str3 = etlkVar2.f;
                        str3.getClass();
                        etkx etkxVar = etntVar3.d;
                        if (etkxVar == null) {
                            etkxVar = etkx.a;
                        }
                        eyax eyaxVar = etkxVar.c;
                        if (eyaxVar == null) {
                            eyaxVar = eyax.a;
                        }
                        eyaxVar.getClass();
                        etkx etkxVar2 = etntVar4.d;
                        if (etkxVar2 == null) {
                            etkxVar2 = etkx.a;
                        }
                        eyax eyaxVar2 = etkxVar2.c;
                        if (eyaxVar2 == null) {
                            eyaxVar2 = eyax.a;
                        }
                        eyaxVar2.getClass();
                        dsosVar = new dsos(str3, eyaxVar, eyaxVar2, new fdae() { // from class: dspo
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                etlk etlkVar3 = etohVar.j;
                                if (etlkVar3 == null) {
                                    etlkVar3 = etlk.a;
                                }
                                dsps dspsVar = this.a;
                                String str4 = str2;
                                fdil.d(dspsVar.b, null, null, new dspq(dspsVar, dsbiVar, dspsVar.c.a(etlkVar3), null), 3);
                                fduf fdufVar = (fduf) dspsVar.e.get(str4);
                                if (fdufVar != null) {
                                    fdufVar.f(null);
                                }
                                dspsVar.f.remove(str4);
                                dspsVar.d.remove(str4);
                                return fctx.a;
                            }
                        });
                    } else {
                        if (!(dxftVarB2 instanceof dxfo)) {
                            throw new fctg();
                        }
                        dxfxVar = (dxfo) dxftVarB2;
                    }
                } else {
                    dsosVar = null;
                }
                if (eehf.b()) {
                    etnj etnjVar3 = dsbiVar.c().f;
                    if (etnjVar3 == null) {
                        etnjVar3 = etnj.a;
                    }
                    int iA2 = etnd.a(etnjVar3.h);
                    if (iA2 != 0 && iA2 == 3) {
                        z = true;
                    }
                    String str4 = etohVar.h;
                    str4.getClass();
                    String str5 = etohVar.g;
                    str5.getClass();
                    dsou dsouVarA = dspp.a(etntVar);
                    dsou dsouVarA2 = dspp.a(etntVar2);
                    boolean z2 = !z;
                    etofVarB = etof.b(etohVar.k);
                    if (etofVarB == null) {
                    }
                    etofVarB.getClass();
                    iOrdinal = etofVarB.ordinal();
                    if (iOrdinal != 0) {
                    }
                    dxfxVar = new dxfx(new dsot(str2, str4, str, dsouVarA, dsouVarA2, z2, i, dsosVar));
                } else {
                    z = false;
                    String str42 = etohVar.h;
                    str42.getClass();
                    String str52 = etohVar.g;
                    str52.getClass();
                    dsou dsouVarA3 = dspp.a(etntVar);
                    dsou dsouVarA22 = dspp.a(etntVar2);
                    boolean z22 = !z;
                    etofVarB = etof.b(etohVar.k);
                    if (etofVarB == null) {
                        etofVarB = etof.UNKNOWN;
                    }
                    etofVarB.getClass();
                    iOrdinal = etofVarB.ordinal();
                    if (iOrdinal != 0) {
                        str = str52;
                        i = 1;
                    } else if (iOrdinal == 1) {
                        str = str52;
                        i = 2;
                    } else {
                        if (iOrdinal != 2) {
                            throw new fctg();
                        }
                        str = str52;
                        i = 3;
                    }
                    dxfxVar = new dxfx(new dsot(str2, str42, str, dsouVarA3, dsouVarA22, z22, i, dsosVar));
                }
            } else {
                if (!(dxftVarB instanceof dxfo)) {
                    throw new fctg();
                }
                dxfxVar = (dxfo) dxftVarB;
            }
        }
        if (dxfxVar.g()) {
            ((eksl) ((eksl) g.j()).g(dxfxVar.f())).q("Failed to create promotion data.");
            return fctx.a;
        }
        Object objC = dxfxVar.c();
        if (objC == null) {
            throw new IllegalStateException("Required value was null.");
        }
        dsot dsotVar = (dsot) objC;
        String str6 = dsotVar.a;
        Map map = this.e;
        if (map.containsKey(str6)) {
            Object obj = map.get(str6);
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (((Number) ((fduf) obj).b().c()).intValue() != 0) {
                etnj etnjVar4 = dsbiVar.c().f;
                if (etnjVar4 == null) {
                    etnjVar4 = etnj.a;
                }
                if (!etnjVar4.f) {
                    this.h.i(dsbiVar);
                    this.d.put(str6, parcelable);
                    Object obj2 = map.get(str6);
                    if (obj2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    ((fduf) obj2).f(dsotVar);
                    return fctx.a;
                }
                Object objB = this.a.b(dsbiVar, dsoo.SUCCESS, fcxyVar);
                if (objB == fcyl.a) {
                    return objB;
                }
            }
        } else {
            Object objB2 = this.a.b(dsbiVar, dsoo.FAILED_VIEW_NOT_FOUND, fcxyVar);
            if (objB2 == fcyl.a) {
                return objB2;
            }
        }
        return fctx.a;
    }
}
