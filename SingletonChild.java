package sandbox;

//シングルトン用の子クラス
public class SingletonChild extends SingletonBase {
	
	/*シングルトン用の部分は基底で実装したため不要*/

	//コンストラクタは外部に見せない
	protected SingletonChild() {
		
	}
	
	//テスト用の出力メソッド
	//先に子クラスであることを出力する
	@Override
	public void print(String sentence) {
		System.out.println("This is the child.");
		super.print(sentence);
	}
}
