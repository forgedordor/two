package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequest;
import java.util.Arrays;
import java.util.List;
import org.whispersystems.curve25519.Curve25519;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class oke {
    private static final ThreadLocal a = new ThreadLocal();
    private final Context b;
    private final ola c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public oke(Context context, ola olaVar) {
        olaVar.getClass();
        this.b = context;
        this.c = olaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0134, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0282, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ojx b(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, int i) throws XmlPullParserException, Resources.NotFoundException {
        int depth;
        String strQ;
        String strQ2;
        Context context;
        int depth2;
        int i2 = i;
        String name = xmlResourceParser.getName();
        name.getClass();
        ojx ojxVarA = this.c.a(name).a();
        Context context2 = this.b;
        ojxVarA.a(context2, attributeSet);
        int i3 = 1;
        int depth3 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == i3 || ((depth = xmlResourceParser.getDepth()) < depth3 && next == 3)) {
                break;
            }
            if (next != 2 || depth > depth3) {
                i2 = i;
            } else {
                String name2 = xmlResourceParser.getName();
                if (fdbq.f("argument", name2)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, oli.b);
                    typedArrayObtainAttributes.getClass();
                    String string = typedArrayObtainAttributes.getString(0);
                    if (string == null) {
                        throw new XmlPullParserException("Arguments must have a name");
                    }
                    ojxVarA.d.d.put(string, c(typedArrayObtainAttributes, resources, i2));
                    typedArrayObtainAttributes.recycle();
                } else if (fdbq.f("deepLink", name2)) {
                    TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(attributeSet, oli.c);
                    typedArrayObtainAttributes2.getClass();
                    String string2 = typedArrayObtainAttributes2.getString(3);
                    String string3 = typedArrayObtainAttributes2.getString(i3);
                    String string4 = typedArrayObtainAttributes2.getString(2);
                    if ((string2 == null || string2.length() == 0) && ((string3 == null || string3.length() == 0) && (string4 == null || string4.length() == 0))) {
                        break;
                    }
                    String strQ3 = null;
                    if (string2 != null) {
                        String packageName = context2.getPackageName();
                        packageName.getClass();
                        strQ = fdgn.q(string2, "${applicationId}", packageName);
                    } else {
                        strQ = null;
                    }
                    if (string3 == null || string3.length() == 0) {
                        strQ2 = null;
                    } else {
                        String packageName2 = context2.getPackageName();
                        packageName2.getClass();
                        strQ2 = fdgn.q(string3, "${applicationId}", packageName2);
                        if (strQ2.length() <= 0) {
                            throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.");
                        }
                    }
                    if (string4 != null) {
                        String packageName3 = context2.getPackageName();
                        packageName3.getClass();
                        strQ3 = fdgn.q(string4, "${applicationId}", packageName3);
                    }
                    final ojs ojsVar = new ojs(strQ, strQ2, strQ3);
                    onf onfVar = ojxVarA.d;
                    List listA = oim.a(onfVar.d, new fdap() { // from class: onb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            ((String) obj).getClass();
                            return Boolean.valueOf(!ojsVar.a().contains(r2));
                        }
                    });
                    if (!listA.isEmpty()) {
                        throw new IllegalArgumentException("Deep link " + ojsVar.c + " can't be used to open destination " + onfVar.a + ".\nFollowing required arguments are missing: " + listA);
                    }
                    onfVar.c.add(ojsVar);
                    typedArrayObtainAttributes2.recycle();
                } else {
                    if (fdbq.f(GroupManagementRequest.ACTION_TAG, name2)) {
                        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, oli.a, 0, 0);
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                        int i4 = i3;
                        oik oikVar = new oik(typedArrayObtainStyledAttributes.getResourceId(i3, 0));
                        okf okfVar = new okf();
                        okfVar.a = typedArrayObtainStyledAttributes.getBoolean(4, false);
                        okfVar.b = typedArrayObtainStyledAttributes.getBoolean(10, false);
                        context = context2;
                        okfVar.b(typedArrayObtainStyledAttributes.getResourceId(7, -1), typedArrayObtainStyledAttributes.getBoolean(8, false), typedArrayObtainStyledAttributes.getBoolean(9, false));
                        okfVar.c = typedArrayObtainStyledAttributes.getResourceId(2, -1);
                        okfVar.d = typedArrayObtainStyledAttributes.getResourceId(3, -1);
                        okfVar.e = typedArrayObtainStyledAttributes.getResourceId(5, -1);
                        okfVar.f = typedArrayObtainStyledAttributes.getResourceId(6, -1);
                        oikVar.b = okfVar.a();
                        Bundle bundleA = lab.a((fcti[]) Arrays.copyOf(new fcti[0], 0));
                        int depth4 = xmlResourceParser.getDepth() + 1;
                        while (true) {
                            int next2 = xmlResourceParser.next();
                            if (next2 == i4 || ((depth2 = xmlResourceParser.getDepth()) < depth4 && next2 == 3)) {
                                break;
                            }
                            if (next2 == 2 && depth2 <= depth4 && fdbq.f("argument", xmlResourceParser.getName())) {
                                TypedArray typedArrayObtainAttributes3 = resources.obtainAttributes(attributeSet, oli.b);
                                typedArrayObtainAttributes3.getClass();
                                String string5 = typedArrayObtainAttributes3.getString(0);
                                if (string5 == null) {
                                    throw new XmlPullParserException("Arguments must have a name");
                                }
                                oil oilVarC = c(typedArrayObtainAttributes3, resources, i2);
                                if (oilVarC.c) {
                                    oilVarC.a(string5, bundleA);
                                }
                                typedArrayObtainAttributes3.recycle();
                            }
                            i2 = i;
                            i4 = 1;
                        }
                        if (!bundleA.isEmpty()) {
                            oikVar.c = bundleA;
                        }
                        if (!ojxVarA.b()) {
                            throw new UnsupportedOperationException("Cannot add action " + resourceId + " to " + ojxVarA + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
                        }
                        if (resourceId == 0) {
                            throw new IllegalArgumentException("Cannot have an action with actionId 0");
                        }
                        ojxVarA.g.f(resourceId, oikVar);
                        typedArrayObtainStyledAttributes.recycle();
                    } else {
                        context = context2;
                        if (fdbq.f("include", name2) && (ojxVarA instanceof oka)) {
                            TypedArray typedArrayObtainAttributes4 = resources.obtainAttributes(attributeSet, old.c);
                            typedArrayObtainAttributes4.getClass();
                            ((oka) ojxVarA).o(a(typedArrayObtainAttributes4.getResourceId(0, 0)));
                            typedArrayObtainAttributes4.recycle();
                        } else if (ojxVarA instanceof oka) {
                            ((oka) ojxVarA).o(b(resources, xmlResourceParser, attributeSet, i));
                        }
                    }
                    i2 = i;
                    context2 = context;
                    i3 = 1;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final oil c(TypedArray typedArray, Resources resources, int i) throws XmlPullParserException, Resources.NotFoundException {
        okq okqVarA;
        Object objC;
        okq okqVar;
        int[] iArr = oli.a;
        boolean z = false;
        boolean z2 = typedArray.getBoolean(3, false);
        ThreadLocal threadLocal = a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        String string = typedArray.getString(2);
        if (string != null) {
            okq okqVar2 = okq.a;
            String resourcePackageName = resources.getResourcePackageName(i);
            if (string.startsWith(Curve25519.JAVA)) {
                try {
                    okqVarA = okk.a("j$" + string.substring(4), resourcePackageName);
                } catch (RuntimeException e) {
                    if (!(e.getCause() instanceof ClassNotFoundException)) {
                        throw e;
                    }
                }
            } else {
                okqVarA = okk.a(string, resourcePackageName);
            }
        } else {
            okqVarA = null;
        }
        if (typedArray.getValue(1, typedValue)) {
            okq okqVar3 = okq.b;
            if (okqVarA == okqVar3) {
                if (typedValue.resourceId != 0) {
                    objC = Integer.valueOf(typedValue.resourceId);
                } else {
                    if (typedValue.type != 16 || typedValue.data != 0) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue.string) + "' for " + okqVarA.e() + ". Must be a reference to a resource.");
                    }
                    objC = 0;
                }
            } else if (typedValue.resourceId != 0) {
                if (okqVarA != null) {
                    throw new XmlPullParserException("unsupported value '" + ((Object) typedValue.string) + "' for " + okqVarA.e() + ". You must use a \"reference\" type to reference other resources.");
                }
                objC = Integer.valueOf(typedValue.resourceId);
                okqVarA = okqVar3;
            } else if (okqVarA == okq.n) {
                objC = typedArray.getString(1);
            } else {
                int i2 = typedValue.type;
                if (i2 == 3) {
                    String string2 = typedValue.string.toString();
                    if (okqVarA == null) {
                        string2.getClass();
                        try {
                            try {
                                try {
                                    try {
                                        okqVar = okq.a;
                                        okqVar.c(string2);
                                    } catch (IllegalArgumentException unused) {
                                        okqVar = okq.h;
                                        okqVar.c(string2);
                                    }
                                } catch (IllegalArgumentException unused2) {
                                    okqVar = okq.e;
                                    okqVar.c(string2);
                                }
                            } catch (IllegalArgumentException unused3) {
                                okqVar = okq.n;
                            }
                        } catch (IllegalArgumentException unused4) {
                            okqVar = okq.k;
                            okqVar.c(string2);
                        }
                        okqVarA = okqVar;
                    }
                    objC = okqVarA.c(string2);
                } else if (i2 == 4) {
                    okqVarA = okd.a(typedValue, okqVarA, okq.h, string, "float");
                    objC = Float.valueOf(typedValue.getFloat());
                } else if (i2 == 5) {
                    okqVarA = okd.a(typedValue, okqVarA, okq.a, string, "dimension");
                    objC = Integer.valueOf((int) typedValue.getDimension(resources.getDisplayMetrics()));
                } else if (i2 == 18) {
                    okqVarA = okd.a(typedValue, okqVarA, okq.k, string, "boolean");
                    objC = Boolean.valueOf(typedValue.data != 0);
                } else {
                    if (typedValue.type < 16 || typedValue.type > 31) {
                        throw new XmlPullParserException("unsupported argument type " + typedValue.type);
                    }
                    okq okqVar4 = okq.h;
                    if (okqVarA == okqVar4) {
                        okqVarA = okd.a(typedValue, okqVarA, okqVar4, string, "float");
                        objC = Float.valueOf(typedValue.data);
                    } else {
                        okqVarA = okd.a(typedValue, okqVarA, okq.a, string, "integer");
                        objC = Integer.valueOf(typedValue.data);
                    }
                }
            }
        } else {
            objC = null;
        }
        if (objC != null) {
            z = true;
        } else {
            objC = null;
        }
        okq okqVar5 = okqVarA != null ? okqVarA : null;
        if (okqVar5 == null) {
            okq okqVar6 = okq.a;
            if (objC instanceof Integer) {
                okqVar5 = okq.a;
            } else if (objC instanceof int[]) {
                okqVar5 = okq.c;
            } else if (objC instanceof Long) {
                okqVar5 = okq.e;
            } else if (objC instanceof long[]) {
                okqVar5 = okq.f;
            } else if (objC instanceof Float) {
                okqVar5 = okq.h;
            } else if (objC instanceof float[]) {
                okqVar5 = okq.i;
            } else if (objC instanceof Boolean) {
                okqVar5 = okq.k;
            } else if (objC instanceof boolean[]) {
                okqVar5 = okq.l;
            } else {
                boolean z3 = objC instanceof String;
                okqVar5 = okq.n;
            }
        }
        return new oil(okqVar5, z2, objC, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final oka a(int i) {
        int next;
        Resources resources = this.b.getResources();
        XmlResourceParser xml = resources.getXml(i);
        xml.getClass();
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        String name = xml.getName();
                        resources.getClass();
                        attributeSetAsAttributeSet.getClass();
                        ojx ojxVarB = b(resources, xml, attributeSetAsAttributeSet, i);
                        if (ojxVarB instanceof oka) {
                            return (oka) ojxVarB;
                        }
                        throw new IllegalArgumentException(a.a(name, "Root element <", "> did not inflate into a NavGraph"));
                    }
                } catch (Exception e) {
                    throw new RuntimeException("Exception inflating " + resources.getResourceName(i) + " line " + xml.getLineNumber(), e);
                }
            } finally {
                xml.close();
            }
        } while (next != 1);
        throw new XmlPullParserException("No start tag found");
    }
}
