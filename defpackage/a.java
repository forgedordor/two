package defpackage;

import android.util.AttributeSet;
import android.view.View;
import java.security.Key;
import java.security.spec.KeySpec;
import java.util.UUID;
import org.bouncycastle.asn1.ASN1Sequence;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class a {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r3v0 java.lang.String), (r1v0 long), (r4v0 java.lang.String) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:15) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String A(long j, String str, String str2) {
        return str + j + str2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r3v0 java.lang.String), (r2v0 java.lang.String), (r4v0 java.lang.String), (r1v0 int) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:18) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String B(int i, String str, String str2, String str3) {
        return str2 + str + str3 + i;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r1v0 java.lang.String)
      (r3v0 java.lang.String)
      (r2v0 java.lang.String)
      (r4v0 java.lang.String)
      (r5v0 java.lang.String)
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:21) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String C(String str, String str2, String str3, String str4, String str5) {
        return str + str3 + str2 + str4 + str5;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r1v0 int), (r2v0 java.lang.String) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:12) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String D(int i, String str) {
        return i + str;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r2v0 java.lang.String)
      (wrap:java.lang.String:0x0000: INVOKE (r1v0 java.lang.Object) STATIC call: java.lang.String.valueOf(java.lang.Object):java.lang.String A[MD:(java.lang.Object):java.lang.String (c), WRAPPED] (LINE:1))
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:16) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String E(Object obj, String str) {
        return str + String.valueOf(obj);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r5v0 java.lang.String), (r3v0 long), (r6v0 java.lang.String), (r1v0 long) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:18) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String F(long j, long j2, String str, String str2) {
        return str + j2 + str2 + j;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r3v0 java.lang.String)
      (r1v0 java.lang.String)
      (r4v0 java.lang.String)
      (wrap:java.lang.String:0x0000: INVOKE (r2v0 java.lang.Object) VIRTUAL call: java.lang.Object.toString():java.lang.String A[MD:():java.lang.String (c), WRAPPED] (LINE:1))
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:22) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String G(String str, Object obj, String str2, String str3) {
        return str2 + str + str3 + obj.toString();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r3v0 java.lang.String)
      (wrap:java.lang.String:0x0000: INVOKE (r2v0 java.lang.Object) STATIC call: java.lang.String.valueOf(java.lang.Object):java.lang.String A[MD:(java.lang.Object):java.lang.String (c), WRAPPED] (LINE:1))
      (r4v0 java.lang.String)
      (wrap:java.lang.String:0x0004: INVOKE (r1v0 java.lang.Object) STATIC call: java.lang.String.valueOf(java.lang.Object):java.lang.String A[MD:(java.lang.Object):java.lang.String (c), WRAPPED] (LINE:5))
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:26) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String H(Object obj, Object obj2, String str, String str2) {
        return str + String.valueOf(obj2) + str2 + String.valueOf(obj);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r2v0 java.lang.String)
      (wrap:java.lang.String:0x0000: INVOKE (r1v0 java.lang.Object) STATIC call: java.lang.String.valueOf(java.lang.Object):java.lang.String A[MD:(java.lang.Object):java.lang.String (c), WRAPPED] (LINE:1))
      (r3v0 java.lang.String)
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:19) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String I(Object obj, String str, String str2) {
        return str + String.valueOf(obj) + str2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r2v0 java.lang.String)
      (wrap:java.lang.String:0x0000: INVOKE (r1v0 java.lang.Object) VIRTUAL call: java.lang.Object.toString():java.lang.String A[MD:():java.lang.String (c), WRAPPED] (LINE:1))
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:16) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String J(Object obj, String str) {
        return str + obj.toString();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r2v0 java.lang.String), (r1v0 char), (r3v0 java.lang.String) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:15) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String K(char c, String str, String str2) {
        return str + c + str2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r3v0 java.lang.String)
      (wrap:java.lang.String:0x0000: INVOKE (r2v0 java.lang.Class) VIRTUAL call: java.lang.Object.toString():java.lang.String A[MD:():java.lang.String (c), WRAPPED] (LINE:1))
      (", but the wrapper available is of type: ")
      (wrap:java.lang.String:0x0008: INVOKE 
      (wrap:java.lang.Class<?>:0x0004: INVOKE (r1v0 java.lang.Object) VIRTUAL call: java.lang.Object.getClass():java.lang.Class A[MD:():java.lang.Class<?> (c), WRAPPED] (LINE:5))
     STATIC call: java.lang.String.valueOf(java.lang.Object):java.lang.String A[MD:(java.lang.Object):java.lang.String (c), WRAPPED] (LINE:9))
      (". Does your peer's @Inject constructor reference the wrong wrapper class?")
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:37) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String L(Object obj, Class cls, String str) {
        return str + cls.toString() + ", but the wrapper available is of type: " + String.valueOf(obj.getClass()) + ". Does your peer's @Inject constructor reference the wrong wrapper class?";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      ("Attempt to inject a Fragment wrapper of type ")
      (wrap:java.lang.String:0x0000: INVOKE (r3v0 java.lang.Class) VIRTUAL call: java.lang.Object.toString():java.lang.String A[MD:():java.lang.String (c), WRAPPED] (LINE:1))
      (", but the wrapper available is of type: ")
      (wrap:java.lang.String:0x0008: INVOKE 
      (wrap:java.lang.Class<?>:0x0004: INVOKE (r2v0 ea) VIRTUAL call: java.lang.Object.getClass():java.lang.Class A[MD:():java.lang.Class<?> (c), WRAPPED] (LINE:5))
     STATIC call: java.lang.String.valueOf(java.lang.Object):java.lang.String A[MD:(java.lang.Object):java.lang.String (c), WRAPPED] (LINE:9))
      (". Does your peer's @Inject constructor reference the wrong wrapper class?")
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:36) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String M(ea eaVar, Class cls) {
        return "Attempt to inject a Fragment wrapper of type " + cls.toString() + ", but the wrapper available is of type: " + String.valueOf(eaVar.getClass()) + ". Does your peer's @Inject constructor reference the wrong wrapper class?";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      ("TikTok View ")
      (wrap:java.lang.String:0x0004: INVOKE 
      (wrap:java.lang.Class<?>:0x0000: INVOKE (r2v0 android.view.View) VIRTUAL call: java.lang.Object.getClass():java.lang.Class A[MD:():java.lang.Class<?> (c), WRAPPED] (LINE:1))
     VIRTUAL call: java.lang.Class.toString():java.lang.String A[MD:():java.lang.String (c), WRAPPED] (LINE:5))
      (", cannot be attached to a non-TikTok Fragment")
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:24) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String O(View view) {
        return "TikTok View " + view.getClass().toString() + ", cannot be attached to a non-TikTok Fragment";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r2v0 java.lang.String)
      (wrap:java.lang.String:0x0000: INVOKE (r1v0 java.lang.Class) VIRTUAL call: java.lang.Class.getName():java.lang.String A[MD:():java.lang.String (c), WRAPPED] (LINE:1))
      (r3v0 java.lang.String)
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:19) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String R(Class cls, String str, String str2) {
        return str + cls.getName() + str2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r3v0 java.lang.String)
      (wrap:java.lang.String:0x0000: INVOKE (r2v0 pim) STATIC call: pip.b(pim):java.lang.String A[MD:(pim):java.lang.String (m), WRAPPED] (LINE:1))
      ("
     Found:
    ")
      (wrap:java.lang.String:0x0004: INVOKE (r1v0 pim) STATIC call: pip.b(pim):java.lang.String A[MD:(pim):java.lang.String (m), WRAPPED] (LINE:5))
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:28) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String S(pim pimVar, pim pimVar2, String str) {
        return str + pip.b(pimVar2) + "\n Found:\n" + pip.b(pimVar);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      ("Cannot get output prefix for key of class ")
      (wrap:java.lang.String:0x0004: INVOKE 
      (wrap:java.lang.Class<?>:0x0000: INVOKE (r3v0 eqsg) VIRTUAL call: java.lang.Object.getClass():java.lang.Class A[MD:():java.lang.Class<?> (c), WRAPPED] (LINE:1))
     VIRTUAL call: java.lang.Class.getName():java.lang.String A[MD:():java.lang.String (c), WRAPPED] (LINE:5))
      (" with parameters ")
      (wrap:java.lang.String:0x000c: INVOKE (wrap:eqst:0x0008: INVOKE (r3v0 eqsg) VIRTUAL call: eqsg.a():eqst A[MD:():eqst (m), WRAPPED] (LINE:9)) STATIC call: java.lang.String.valueOf(java.lang.Object):java.lang.String A[MD:(java.lang.Object):java.lang.String (c), WRAPPED] (LINE:13))
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:35) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String T(eqsg eqsgVar) {
        return "Cannot get output prefix for key of class " + eqsgVar.getClass().getName() + " with parameters " + String.valueOf(eqsgVar.a());
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r2v0 java.lang.String)
      (wrap:int:0x0000: INVOKE (r1v0 ermy) VIRTUAL call: ermy.a():int A[MD:():int (m), WRAPPED] (LINE:1))
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:16) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String U(ermy ermyVar, String str) {
        return str + ermyVar.a();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r3v0 java.lang.String)
      (r1v0 java.lang.String)
      (r4v0 java.lang.String)
      (wrap:java.lang.String:0x0000: INVOKE (r2v0 etdb) VIRTUAL call: etdb.f():java.lang.String A[MD:():java.lang.String (m), WRAPPED] (LINE:1))
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:22) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String V(String str, etdb etdbVar, String str2, String str3) {
        return str2 + str + str3 + etdbVar.f();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      ("Bad sequence size: ")
      (wrap:int:0x0000: INVOKE (r2v0 org.bouncycastle.asn1.ASN1Sequence) VIRTUAL call: org.bouncycastle.asn1.ASN1Sequence.e():int A[MD:():int (m), WRAPPED] (LINE:1))
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:15) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String W(ASN1Sequence aSN1Sequence) {
        return "Bad sequence size: " + aSN1Sequence.e();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r2v0 java.lang.String)
      (wrap:java.lang.String:0x0004: INVOKE 
      (wrap:java.lang.Class<?>:0x0000: INVOKE (r1v0 java.security.spec.KeySpec) VIRTUAL call: java.lang.Object.getClass():java.lang.Class A[MD:():java.lang.Class<?> (c), WRAPPED] (LINE:1))
     STATIC call: java.lang.String.valueOf(java.lang.Object):java.lang.String A[MD:(java.lang.Object):java.lang.String (c), WRAPPED] (LINE:5))
      (".")
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:25) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String X(KeySpec keySpec, String str) {
        return str + String.valueOf(keySpec.getClass()) + ".";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r2v0 java.lang.String)
      (wrap:java.lang.String:0x0004: INVOKE 
      (wrap:java.lang.Class<?>:0x0000: INVOKE (r1v0 java.security.Key) VIRTUAL call: java.lang.Object.getClass():java.lang.Class A[MD:():java.lang.Class<?> (c), WRAPPED] (LINE:1))
     STATIC call: java.lang.String.valueOf(java.lang.Object):java.lang.String A[MD:(java.lang.Object):java.lang.String (c), WRAPPED] (LINE:5))
      (".")
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:25) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String Y(Key key, String str) {
        return str + String.valueOf(key.getClass()) + ".";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r2v0 java.lang.String), (r1v0 java.lang.String), (r3v0 java.lang.String) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:15) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String a(String str, String str2, String str3) {
        return str2 + str + str3;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r2v0 java.lang.String)
      (wrap:java.lang.String:0x0000: INVOKE (r1v0 java.lang.Object) VIRTUAL call: java.lang.Object.toString():java.lang.String A[MD:():java.lang.String (c), WRAPPED] (LINE:1))
      (r3v0 java.lang.String)
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:19) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String b(Object obj, String str, String str2) {
        return str + obj.toString() + str2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r3v0 java.lang.String)
      (wrap:java.lang.String:0x0000: INVOKE (r2v0 java.lang.Object) VIRTUAL call: java.lang.Object.toString():java.lang.String A[MD:():java.lang.String (c), WRAPPED] (LINE:1))
      (r4v0 java.lang.String)
      (wrap:java.lang.String:0x0004: INVOKE (r1v0 java.lang.Object) VIRTUAL call: java.lang.Object.toString():java.lang.String A[MD:():java.lang.String (c), WRAPPED] (LINE:5))
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:26) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String c(Object obj, Object obj2, String str, String str2) {
        return str + obj2.toString() + str2 + obj.toString();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r3v0 java.lang.String)
      (r2v0 java.lang.String)
      (r4v0 java.lang.String)
      (r1v0 java.lang.String)
      (r5v0 java.lang.String)
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:21) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String d(String str, String str2, String str3, String str4, String str5) {
        return str3 + str2 + str4 + str + str5;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r2v0 java.lang.String), (r1v0 int), (r3v0 java.lang.String) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:15) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String e(int i, String str, String str2) {
        return str + i + str2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r2v0 java.lang.String), (r3v0 java.lang.String), (r1v0 int) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:15) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String f(int i, String str, String str2) {
        return str + str2 + i;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r2v0 java.lang.String), (r1v0 int) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:12) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String g(int i, String str) {
        return str + i;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r2v0 java.lang.String), (r1v0 java.lang.Object), (r3v0 java.lang.String) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:15) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String h(Object obj, String str, String str2) {
        return str + obj + str2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r3v0 java.lang.String), (r2v0 java.lang.Object), (r4v0 java.lang.String), (r1v0 java.lang.Object) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:18) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String i(Object obj, Object obj2, String str, String str2) {
        return str + obj2 + str2 + obj;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r3v0 java.lang.String)
      (r2v0 java.lang.Object)
      (r4v0 java.lang.String)
      (r1v0 java.lang.Object)
      (r5v0 java.lang.String)
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:21) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String j(Object obj, Object obj2, String str, String str2, String str3) {
        return str + obj2 + str2 + obj + str3;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (wrap:java.lang.String:0x0005: INVOKE (r2v0 android.util.AttributeSet) INTERFACE call: android.util.AttributeSet.getPositionDescription():java.lang.String A[MD:():java.lang.String (c), WRAPPED] (LINE:6))
      (r3v0 java.lang.String)
      (r1v0 java.lang.String)
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:19) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String k(String str, AttributeSet attributeSet, String str2) {
        return attributeSet.getPositionDescription() + str2 + str;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r2v0 java.lang.String), (r1v0 java.lang.Object) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:12) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String l(Object obj, String str) {
        return str + obj;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r3v0 java.lang.String), (r2v0 java.lang.String), (r4v0 java.lang.String), (r1v0 java.lang.Object) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:18) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String m(Object obj, String str, String str2, String str3) {
        return str2 + str + str3 + obj;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r3v0 java.lang.String), (r2v0 java.lang.String), (r4v0 java.lang.String), (r1v0 java.lang.String) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:18) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String n(String str, String str2, String str3, String str4) {
        return str3 + str2 + str4 + str;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r3v0 java.lang.String)
      (wrap:java.lang.String:0x0000: INVOKE (r1v0 java.lang.Object) STATIC call: java.lang.String.valueOf(java.lang.Object):java.lang.String A[MD:(java.lang.Object):java.lang.String (c), WRAPPED] (LINE:1))
      (r4v0 java.lang.String)
      (wrap:java.lang.String:0x0004: INVOKE (r2v0 java.lang.Object) VIRTUAL call: java.lang.Object.toString():java.lang.String A[MD:():java.lang.String (c), WRAPPED] (LINE:5))
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:26) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String p(Object obj, Object obj2, String str, String str2) {
        return str + String.valueOf(obj) + str2 + obj2.toString();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r2v0 java.lang.String), (r3v0 java.lang.String), (r1v0 java.lang.String) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:15) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String q(String str, String str2, String str3) {
        return str2 + str3 + str;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r2v0 java.lang.String), (r1v0 boolean) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:12) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String r(boolean z, String str) {
        return str + z;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r3v0 java.lang.String), (r2v0 int), (r4v0 java.lang.String), (r1v0 int) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:18) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String s(int i, int i2, String str, String str2) {
        return str + i2 + str2 + i;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r4v0 java.lang.String)
      (r3v0 java.lang.Object)
      (r5v0 java.lang.String)
      (r2v0 java.lang.Object)
      (r6v0 java.lang.String)
      (r1v0 java.lang.Object)
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:24) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String t(Object obj, Object obj2, Object obj3, String str, String str2, String str3) {
        return str + obj3 + str2 + obj2 + str3 + obj;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r3v0 java.lang.String), (r1v0 long) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:12) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String u(long j, String str) {
        return str + j;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r2v0 java.lang.String), (r1v0 java.lang.String) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:12) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String v(String str, String str2) {
        return str2 + str;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (wrap:java.lang.String:0x0005: INVOKE (r1v0 java.lang.Class) VIRTUAL call: java.lang.Class.getCanonicalName():java.lang.String A[MD:():java.lang.String (c), WRAPPED] (LINE:6))
      ("-")
      (wrap:java.util.UUID:0x0011: INVOKE  STATIC call: java.util.UUID.randomUUID():java.util.UUID A[MD:():java.util.UUID (c), WRAPPED] (LINE:18))
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:25) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String w(Class cls) {
        return cls.getCanonicalName() + "-" + UUID.randomUUID();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r1v0 java.lang.String), (r2v0 java.lang.String) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:12) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String x(String str, String str2) {
        return str + str2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r3v0 java.lang.String), (r2v0 int), (r4v0 java.lang.String), (r1v0 java.lang.Object) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:18) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String y(Object obj, int i, String str, String str2) {
        return str + i + str2 + obj;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT (r3v0 java.lang.String), (r2v0 int), (r4v0 java.lang.String), (r1v0 int), (r5v0 java.lang.String) A[MD:():java.lang.String (c), SYNTHETIC] (LINE:21) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String z(int i, int i2, String str, String str2, String str3) {
        return str + i2 + str2 + i + str3;
    }
}
