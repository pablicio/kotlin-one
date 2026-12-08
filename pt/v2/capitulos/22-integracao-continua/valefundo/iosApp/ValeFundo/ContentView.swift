import SwiftUI
import Shared

struct TelaCompose: UIViewControllerRepresentable {
    func makeUIViewController(
        context: Context
    ) -> UIViewController {
        MainViewControllerKt.MainViewController()
    }

    func updateUIViewController(
        _ controller: UIViewController,
        context: Context
    ) {}
}

struct ContentView: View {
    var body: some View {
        TelaCompose().ignoresSafeArea()
    }
}
