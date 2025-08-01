package sandbox;

//シングルトン用の基底クラス
public class SingletonBase {
	
	//唯一のインスタンス
	//最初の時点で代入しておく
	private static SingletonBase instance = new SingletonChild();
	
	//インスタンスの取得
	public static SingletonBase getInstance() {
		return instance;
	}
	
	//コンストラクタは外部に見せない
	protected SingletonBase() {
		
	}
	
	//テスト用の出力メソッド
	public void print(String sentence) {
		System.out.println(sentence);
	}
	
	
	

}
