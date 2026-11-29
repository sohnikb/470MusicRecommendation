Rails.application.routes.draw do
  root "music_search#index"
  get "music", to: "music_search#index", as: :music_search
  # Define your application routes per the DSL in https://guides.rubyonrails.org/routing.html

  # Defines the root path route ("/")
  # root "articles#index"
end
